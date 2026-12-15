// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class v3e {
    public static vwe a;

    public static el0 a(Bitmap bitmap) {
        try {
            vwe vweVar = a;
            z6f.i(vweVar, "IBitmapDescriptorFactory is not initialized");
            ele eleVar = (ele) vweVar;
            Parcel R = eleVar.R();
            zvd.b(R, bitmap);
            Parcel Q = eleVar.Q(R, 6);
            hr5 T = ez7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            oad.g(e);
            return null;
        }
    }

    public static el0 b(int i) {
        try {
            vwe vweVar = a;
            z6f.i(vweVar, "IBitmapDescriptorFactory is not initialized");
            ele eleVar = (ele) vweVar;
            Parcel R = eleVar.R();
            R.writeInt(i);
            Parcel Q = eleVar.Q(R, 1);
            hr5 T = ez7.T(Q.readStrongBinder());
            Q.recycle();
            return new el0(T, (byte) 0);
        } catch (RemoteException e) {
            oad.g(e);
            return null;
        }
    }
}
