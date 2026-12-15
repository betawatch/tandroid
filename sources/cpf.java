// default package

import android.os.Parcel;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cpf extends wed {
    public final kr5 Z(iz7 iz7Var, String str, int i, iz7 iz7Var2) {
        Parcel R = R();
        fwd.b(R, iz7Var);
        R.writeString(str);
        R.writeInt(i);
        fwd.b(R, iz7Var2);
        Parcel P = P(R, 2);
        kr5 T = iz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final kr5 a0(iz7 iz7Var, String str, int i, iz7 iz7Var2) {
        Parcel R = R();
        fwd.b(R, iz7Var);
        R.writeString(str);
        R.writeInt(i);
        fwd.b(R, iz7Var2);
        Parcel P = P(R, 3);
        kr5 T = iz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
