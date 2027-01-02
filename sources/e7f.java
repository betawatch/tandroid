// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class e7f {
    public static WeakReference d;
    public final SharedPreferences a;
    public lu6 b;
    public final ScheduledThreadPoolExecutor c;

    public e7f(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized c5f a() {
        c5f c5fVar;
        String L0 = this.b.L0();
        Pattern pattern = c5f.d;
        c5fVar = null;
        if (!TextUtils.isEmpty(L0)) {
            String[] split = L0.split("!", -1);
            if (split.length == 2) {
                c5fVar = new c5f(split[0], split[1]);
            }
        }
        return c5fVar;
    }

    public final synchronized void b() {
        this.b = lu6.B0(this.a, this.c);
    }

    public final synchronized void c(c5f c5fVar) {
        this.b.P0(c5fVar.c);
    }
}
