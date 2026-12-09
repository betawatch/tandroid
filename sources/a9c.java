// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a9c {
    public static WeakReference d;
    public final SharedPreferences a;
    public kv9 b;
    public final ScheduledThreadPoolExecutor c;

    public a9c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized n6c a() {
        n6c n6cVar;
        String w = this.b.w();
        Pattern pattern = n6c.d;
        n6cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                n6cVar = new n6c(split[0], split[1]);
            }
        }
        return n6cVar;
    }

    public final synchronized void b() {
        this.b = kv9.j(this.a, this.c);
    }

    public final synchronized void c(n6c n6cVar) {
        this.b.z(n6cVar.c);
    }
}
