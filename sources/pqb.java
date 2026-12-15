// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pqb {
    public static final pqb a = new pqb();

    public final rqb a(Looper looper, Handler.Callback callback) {
        return new rqb(new Handler(looper, callback));
    }
}
