// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class t39 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
