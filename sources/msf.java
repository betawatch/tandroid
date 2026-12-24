// default package

import android.os.Parcel;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class msf extends iid {
    public final xr5 Z(o08 o08Var, String str, int i, o08 o08Var2) {
        Parcel R = R();
        rzd.b(R, o08Var);
        R.writeString(str);
        R.writeInt(i);
        rzd.b(R, o08Var2);
        Parcel P = P(R, 2);
        xr5 T = o08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final xr5 a0(o08 o08Var, String str, int i, o08 o08Var2) {
        Parcel R = R();
        rzd.b(R, o08Var);
        R.writeString(str);
        R.writeInt(i);
        rzd.b(R, o08Var2);
        Parcel P = P(R, 3);
        xr5 T = o08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
