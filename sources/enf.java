// default package

import android.os.Parcel;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class enf extends wed {
    public final kr5 Z(iz7 iz7Var, String str, int i) {
        Parcel R = R();
        fwd.b(R, iz7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        kr5 T = iz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final kr5 a0(iz7 iz7Var, String str, int i) {
        Parcel R = R();
        fwd.b(R, iz7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        kr5 T = iz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final kr5 b0(iz7 iz7Var, String str, boolean z, long j) {
        Parcel R = R();
        fwd.b(R, iz7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        kr5 T = iz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final kr5 c0(iz7 iz7Var, String str, int i, iz7 iz7Var2) {
        Parcel R = R();
        fwd.b(R, iz7Var);
        R.writeString(str);
        R.writeInt(i);
        fwd.b(R, iz7Var2);
        Parcel P = P(R, 8);
        kr5 T = iz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
