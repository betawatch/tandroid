// default package

import android.os.Parcel;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class skf extends mad {
    public final wo5 Z(zv7 zv7Var, String str, int i, zv7 zv7Var2) {
        Parcel R = R();
        vrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(i);
        vrd.b(R, zv7Var2);
        Parcel P = P(R, 2);
        wo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final wo5 a0(zv7 zv7Var, String str, int i, zv7 zv7Var2) {
        Parcel R = R();
        vrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(i);
        vrd.b(R, zv7Var2);
        Parcel P = P(R, 3);
        wo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
