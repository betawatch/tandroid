// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class d27 extends Binder implements nw5 {
    public static nw5 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof nw5)) {
            return (nw5) queryLocalInterface;
        }
        mw5 mw5Var = new mw5();
        mw5Var.a = iBinder;
        return mw5Var;
    }
}
