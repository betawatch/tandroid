// default package

import android.os.Parcel;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tkf extends nad {
    public final vo5 Z(zv7 zv7Var, String str, int i, zv7 zv7Var2) {
        Parcel R = R();
        wrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(i);
        wrd.b(R, zv7Var2);
        Parcel P = P(R, 2);
        vo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final vo5 a0(zv7 zv7Var, String str, int i, zv7 zv7Var2) {
        Parcel R = R();
        wrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(i);
        wrd.b(R, zv7Var2);
        Parcel P = P(R, 3);
        vo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
