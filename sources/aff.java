// default package

import android.os.Parcel;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aff extends s6d {
    public final zl5 Z(ws7 ws7Var, String str, int i) {
        Parcel R = R();
        aod.b(R, ws7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        zl5 T = ws7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final zl5 a0(ws7 ws7Var, String str, int i) {
        Parcel R = R();
        aod.b(R, ws7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        zl5 T = ws7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final zl5 b0(ws7 ws7Var, String str, boolean z, long j) {
        Parcel R = R();
        aod.b(R, ws7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        zl5 T = ws7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final zl5 c0(ws7 ws7Var, String str, int i, ws7 ws7Var2) {
        Parcel R = R();
        aod.b(R, ws7Var);
        R.writeString(str);
        R.writeInt(i);
        aod.b(R, ws7Var2);
        Parcel P = P(R, 8);
        zl5 T = ws7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
