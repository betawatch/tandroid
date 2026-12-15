// default package

import android.os.Parcel;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class epf extends yed {
    public final mr5 Z(kz7 kz7Var, String str, int i, kz7 kz7Var2) {
        Parcel R = R();
        hwd.b(R, kz7Var);
        R.writeString(str);
        R.writeInt(i);
        hwd.b(R, kz7Var2);
        Parcel P = P(R, 2);
        mr5 T = kz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final mr5 a0(kz7 kz7Var, String str, int i, kz7 kz7Var2) {
        Parcel R = R();
        hwd.b(R, kz7Var);
        R.writeString(str);
        R.writeInt(i);
        hwd.b(R, kz7Var2);
        Parcel P = P(R, 3);
        mr5 T = kz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
