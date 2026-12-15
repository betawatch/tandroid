// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class hv6 extends Binder implements nq5 {
    public static nq5 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof nq5)) {
            return (nq5) queryLocalInterface;
        }
        mq5 mq5Var = new mq5();
        mq5Var.a = iBinder;
        return mq5Var;
    }
}
