// default package

import android.os.Parcel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qhh extends p9f {
    public final ax5 Z(h68 h68Var, String str, int i) {
        Parcel R = R();
        vqf.b(R, h68Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        ax5 T = h68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ax5 a0(h68 h68Var, String str, int i) {
        Parcel R = R();
        vqf.b(R, h68Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        ax5 T = h68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ax5 b0(h68 h68Var, String str, boolean z, long j) {
        Parcel R = R();
        vqf.b(R, h68Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        ax5 T = h68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ax5 c0(h68 h68Var, String str, int i, h68 h68Var2) {
        Parcel R = R();
        vqf.b(R, h68Var);
        R.writeString(str);
        R.writeInt(i);
        vqf.b(R, h68Var2);
        Parcel P = P(R, 8);
        ax5 T = h68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
