// default package

import android.os.Parcel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nki extends ucg {
    public final lm5 Z(xt7 xt7Var, String str, int i) {
        Parcel R = R();
        utg.b(R, xt7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        lm5 T = xt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final lm5 a0(xt7 xt7Var, String str, int i) {
        Parcel R = R();
        utg.b(R, xt7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        lm5 T = xt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final lm5 b0(xt7 xt7Var, String str, boolean z, long j) {
        Parcel R = R();
        utg.b(R, xt7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        lm5 T = xt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final lm5 c0(xt7 xt7Var, String str, int i, xt7 xt7Var2) {
        Parcel R = R();
        utg.b(R, xt7Var);
        R.writeString(str);
        R.writeInt(i);
        utg.b(R, xt7Var2);
        Parcel P = P(R, 8);
        lm5 T = xt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
