// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class pzf {
    public static urg a;

    public static mm0 a(Bitmap bitmap) {
        try {
            urg urgVar = a;
            t2h.i(urgVar, "IBitmapDescriptorFactory is not initialized");
            egg eggVar = (egg) urgVar;
            Parcel R = eggVar.R();
            brf.b(R, bitmap);
            Parcel Q = eggVar.Q(R, 6);
            ax5 T = h68.T(Q.readStrongBinder());
            Q.recycle();
            return new mm0(T, (byte) 0);
        } catch (RemoteException e) {
            j9f.j(e);
            return null;
        }
    }

    public static mm0 b(int i) {
        try {
            urg urgVar = a;
            t2h.i(urgVar, "IBitmapDescriptorFactory is not initialized");
            egg eggVar = (egg) urgVar;
            Parcel R = eggVar.R();
            R.writeInt(i);
            Parcel Q = eggVar.Q(R, 1);
            ax5 T = h68.T(Q.readStrongBinder());
            Q.recycle();
            return new mm0(T, (byte) 0);
        } catch (RemoteException e) {
            j9f.j(e);
            return null;
        }
    }
}
