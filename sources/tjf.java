// default package

import android.os.Parcel;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class tjf extends o9d {
    public final ao5 Z(jv7 jv7Var, String str, int i, jv7 jv7Var2) {
        Parcel R = R();
        wqd.b(R, jv7Var);
        R.writeString(str);
        R.writeInt(i);
        wqd.b(R, jv7Var2);
        Parcel P = P(R, 2);
        ao5 T = jv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ao5 a0(jv7 jv7Var, String str, int i, jv7 jv7Var2) {
        Parcel R = R();
        wqd.b(R, jv7Var);
        R.writeString(str);
        R.writeInt(i);
        wqd.b(R, jv7Var2);
        Parcel P = P(R, 3);
        ao5 T = jv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
