// default package

import android.os.Parcel;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sgf extends k8d {
    public final dn5 Z(eu7 eu7Var, String str, int i) {
        Parcel R = R();
        spd.b(R, eu7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        dn5 T = eu7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final dn5 a0(eu7 eu7Var, String str, int i) {
        Parcel R = R();
        spd.b(R, eu7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        dn5 T = eu7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final dn5 b0(eu7 eu7Var, String str, boolean z, long j) {
        Parcel R = R();
        spd.b(R, eu7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        dn5 T = eu7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final dn5 c0(eu7 eu7Var, String str, int i, eu7 eu7Var2) {
        Parcel R = R();
        spd.b(R, eu7Var);
        R.writeString(str);
        R.writeInt(i);
        spd.b(R, eu7Var2);
        Parcel P = P(R, 8);
        dn5 T = eu7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
