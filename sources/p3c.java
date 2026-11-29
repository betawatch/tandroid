// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p3c {
    public static WeakReference d;
    public final SharedPreferences a;
    public gq9 b;
    public final ScheduledThreadPoolExecutor c;

    public p3c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized a1c a() {
        a1c a1cVar;
        String w = this.b.w();
        Pattern pattern = a1c.d;
        a1cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                a1cVar = new a1c(split[0], split[1]);
            }
        }
        return a1cVar;
    }

    public final synchronized void b() {
        this.b = gq9.l(this.a, this.c);
    }

    public final synchronized void c(a1c a1cVar) {
        this.b.z(a1cVar.c);
    }
}
