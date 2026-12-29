// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class tvg {
    public static knh a;

    public static kq6 a(Bitmap bitmap) {
        try {
            knh knhVar = a;
            ryh.i(knhVar, "IBitmapDescriptorFactory is not initialized");
            vbh vbhVar = (vbh) knhVar;
            Parcel R = vbhVar.R();
            smg.b(R, bitmap);
            Parcel Q = vbhVar.Q(R, 6);
            pr5 T = u08.T(Q.readStrongBinder());
            Q.recycle();
            return new kq6(T);
        } catch (RemoteException e) {
            i3g.k(e);
            return null;
        }
    }

    public static kq6 b(int i) {
        try {
            knh knhVar = a;
            ryh.i(knhVar, "IBitmapDescriptorFactory is not initialized");
            vbh vbhVar = (vbh) knhVar;
            Parcel R = vbhVar.R();
            R.writeInt(i);
            Parcel Q = vbhVar.Q(R, 1);
            pr5 T = u08.T(Q.readStrongBinder());
            Q.recycle();
            return new kq6(T);
        } catch (RemoteException e) {
            i3g.k(e);
            return null;
        }
    }
}
