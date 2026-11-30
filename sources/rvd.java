// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class rvd {
    public static dpe a;

    public static kp9 a(Bitmap bitmap) {
        try {
            dpe dpeVar = a;
            vye.i(dpeVar, "IBitmapDescriptorFactory is not initialized");
            kde kdeVar = (kde) dpeVar;
            Parcel R = kdeVar.R();
            god.b(R, bitmap);
            Parcel Q = kdeVar.Q(R, 6);
            zl5 T = ws7.T(Q.readStrongBinder());
            Q.recycle();
            return new kp9(T);
        } catch (RemoteException e) {
            m6d.i(e);
            return null;
        }
    }

    public static kp9 b(int i) {
        try {
            dpe dpeVar = a;
            vye.i(dpeVar, "IBitmapDescriptorFactory is not initialized");
            kde kdeVar = (kde) dpeVar;
            Parcel R = kdeVar.R();
            R.writeInt(i);
            Parcel Q = kdeVar.Q(R, 1);
            zl5 T = ws7.T(Q.readStrongBinder());
            Q.recycle();
            return new kp9(T);
        } catch (RemoteException e) {
            m6d.i(e);
            return null;
        }
    }
}
