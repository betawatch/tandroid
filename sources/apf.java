// default package

import android.os.Parcel;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class apf extends ued {
    public final jr5 Z(hz7 hz7Var, String str, int i, hz7 hz7Var2) {
        Parcel R = R();
        dwd.b(R, hz7Var);
        R.writeString(str);
        R.writeInt(i);
        dwd.b(R, hz7Var2);
        Parcel P = P(R, 2);
        jr5 T = hz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jr5 a0(hz7 hz7Var, String str, int i, hz7 hz7Var2) {
        Parcel R = R();
        dwd.b(R, hz7Var);
        R.writeString(str);
        R.writeInt(i);
        dwd.b(R, hz7Var2);
        Parcel P = P(R, 3);
        jr5 T = hz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
