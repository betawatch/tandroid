// default package

import android.os.Parcel;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lbi extends o1g {
    public final nr5 Z(oz7 oz7Var, String str, int i, oz7 oz7Var2) {
        Parcel R = R();
        sig.b(R, oz7Var);
        R.writeString(str);
        R.writeInt(i);
        sig.b(R, oz7Var2);
        Parcel P = P(R, 2);
        nr5 T = oz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final nr5 a0(oz7 oz7Var, String str, int i, oz7 oz7Var2) {
        Parcel R = R();
        sig.b(R, oz7Var);
        R.writeString(str);
        R.writeInt(i);
        sig.b(R, oz7Var2);
        Parcel P = P(R, 3);
        nr5 T = oz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
