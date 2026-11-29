// default package

import android.os.Parcel;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class khf extends e7d {
    public final um5 Z(gt7 gt7Var, String str, int i, gt7 gt7Var2) {
        Parcel R = R();
        mod.b(R, gt7Var);
        R.writeString(str);
        R.writeInt(i);
        mod.b(R, gt7Var2);
        Parcel P = P(R, 2);
        um5 T = gt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final um5 a0(gt7 gt7Var, String str, int i, gt7 gt7Var2) {
        Parcel R = R();
        mod.b(R, gt7Var);
        R.writeString(str);
        R.writeInt(i);
        mod.b(R, gt7Var2);
        Parcel P = P(R, 3);
        um5 T = gt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
