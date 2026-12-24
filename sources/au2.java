// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class au2 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
