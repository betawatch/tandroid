// default package

import android.os.Parcel;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lzf extends kpd {
    public final ew5 Z(l58 l58Var, String str, int i, l58 l58Var2) {
        Parcel R = R();
        o6e.b(R, l58Var);
        R.writeString(str);
        R.writeInt(i);
        o6e.b(R, l58Var2);
        Parcel P = P(R, 2);
        ew5 T = l58.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ew5 a0(l58 l58Var, String str, int i, l58 l58Var2) {
        Parcel R = R();
        o6e.b(R, l58Var);
        R.writeString(str);
        R.writeInt(i);
        o6e.b(R, l58Var2);
        Parcel P = P(R, 3);
        ew5 T = l58.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
