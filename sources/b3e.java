// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b3e {
    public static WeakReference d;
    public final SharedPreferences a;
    public sg8 b;
    public final ScheduledThreadPoolExecutor c;

    public b3e(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized p0e a() {
        p0e p0eVar;
        String U = this.b.U();
        Pattern pattern = p0e.d;
        p0eVar = null;
        if (!TextUtils.isEmpty(U)) {
            String[] split = U.split("!", -1);
            if (split.length == 2) {
                p0eVar = new p0e(split[0], split[1]);
            }
        }
        return p0eVar;
    }

    public final synchronized void b() {
        this.b = sg8.F(this.a, this.c);
    }

    public final synchronized void c(p0e p0eVar) {
        this.b.Y(p0eVar.c);
    }
}
