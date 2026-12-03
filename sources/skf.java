// default package

import android.os.Parcel;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class skf extends mad {
    public final uo5 Z(yv7 yv7Var, String str, int i, yv7 yv7Var2) {
        Parcel R = R();
        vrd.b(R, yv7Var);
        R.writeString(str);
        R.writeInt(i);
        vrd.b(R, yv7Var2);
        Parcel P = P(R, 2);
        uo5 T = yv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final uo5 a0(yv7 yv7Var, String str, int i, yv7 yv7Var2) {
        Parcel R = R();
        vrd.b(R, yv7Var);
        R.writeString(str);
        R.writeInt(i);
        vrd.b(R, yv7Var2);
        Parcel P = P(R, 3);
        uo5 T = yv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
