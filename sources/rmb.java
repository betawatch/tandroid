// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rmb {
    public static final rmb a = new rmb();

    public final tmb a(Looper looper, Handler.Callback callback) {
        return new tmb(new Handler(looper, callback));
    }
}
