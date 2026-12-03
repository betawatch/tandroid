// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qmb {
    public static final qmb a = new qmb();

    public final smb a(Looper looper, Handler.Callback callback) {
        return new smb(new Handler(looper, callback));
    }
}
