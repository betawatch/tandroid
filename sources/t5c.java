// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class t5c {
    public static WeakReference d;
    public final SharedPreferences a;
    public is9 b;
    public final ScheduledThreadPoolExecutor c;

    public t5c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized f3c a() {
        f3c f3cVar;
        String t = this.b.t();
        Pattern pattern = f3c.d;
        f3cVar = null;
        if (!TextUtils.isEmpty(t)) {
            String[] split = t.split("!", -1);
            if (split.length == 2) {
                f3cVar = new f3c(split[0], split[1]);
            }
        }
        return f3cVar;
    }

    public final synchronized void b() {
        this.b = is9.i(this.a, this.c);
    }

    public final synchronized void c(f3c f3cVar) {
        this.b.z(f3cVar.c);
    }
}
