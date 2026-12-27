// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o4e {
    public static WeakReference d;
    public final SharedPreferences a;
    public sh8 b;
    public final ScheduledThreadPoolExecutor c;

    public o4e(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized c2e a() {
        c2e c2eVar;
        String U = this.b.U();
        Pattern pattern = c2e.d;
        c2eVar = null;
        if (!TextUtils.isEmpty(U)) {
            String[] split = U.split("!", -1);
            if (split.length == 2) {
                c2eVar = new c2e(split[0], split[1]);
            }
        }
        return c2eVar;
    }

    public final synchronized void b() {
        this.b = sh8.F(this.a, this.c);
    }

    public final synchronized void c(c2e c2eVar) {
        this.b.Y(c2eVar.c);
    }
}
