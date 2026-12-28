// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class e39 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
