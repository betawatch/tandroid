// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class g3h {
    public static ruh a;

    public static pk6 a(Bitmap bitmap) {
        try {
            ruh ruhVar = a;
            c7i.i(ruhVar, "IBitmapDescriptorFactory is not initialized");
            cjh cjhVar = (cjh) ruhVar;
            Parcel R = cjhVar.R();
            aug.b(R, bitmap);
            Parcel Q = cjhVar.Q(R, 6);
            lm5 T = xt7.T(Q.readStrongBinder());
            Q.recycle();
            return new pk6(T);
        } catch (RemoteException e) {
            tag.k(e);
            return null;
        }
    }

    public static pk6 b(int i) {
        try {
            ruh ruhVar = a;
            c7i.i(ruhVar, "IBitmapDescriptorFactory is not initialized");
            cjh cjhVar = (cjh) ruhVar;
            Parcel R = cjhVar.R();
            R.writeInt(i);
            Parcel Q = cjhVar.Q(R, 1);
            lm5 T = xt7.T(Q.readStrongBinder());
            Q.recycle();
            return new pk6(T);
        } catch (RemoteException e) {
            tag.k(e);
            return null;
        }
    }
}
