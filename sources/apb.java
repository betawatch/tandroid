// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class apb {
    public static final apb a = new apb();

    public final cpb a(Looper looper, Handler.Callback callback) {
        return new cpb(new Handler(looper, callback));
    }
}
