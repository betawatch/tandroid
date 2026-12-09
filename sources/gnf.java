// default package

import android.os.Parcel;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gnf extends add {
    public final nq5 Z(uy7 uy7Var, String str, int i, uy7 uy7Var2) {
        Parcel R = R();
        iud.b(R, uy7Var);
        R.writeString(str);
        R.writeInt(i);
        iud.b(R, uy7Var2);
        Parcel P = P(R, 2);
        nq5 T = uy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final nq5 a0(uy7 uy7Var, String str, int i, uy7 uy7Var2) {
        Parcel R = R();
        iud.b(R, uy7Var);
        R.writeString(str);
        R.writeInt(i);
        iud.b(R, uy7Var2);
        Parcel P = P(R, 3);
        nq5 T = uy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
