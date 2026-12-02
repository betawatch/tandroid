// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class m6c {
    public static WeakReference d;
    public final SharedPreferences a;
    public ys9 b;
    public final ScheduledThreadPoolExecutor c;

    public m6c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized y3c a() {
        y3c y3cVar;
        String w = this.b.w();
        Pattern pattern = y3c.d;
        y3cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                y3cVar = new y3c(split[0], split[1]);
            }
        }
        return y3cVar;
    }

    public final synchronized void b() {
        this.b = ys9.l(this.a, this.c);
    }

    public final synchronized void c(y3c y3cVar) {
        this.b.z(y3cVar.c);
    }
}
