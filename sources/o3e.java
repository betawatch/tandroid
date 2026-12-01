// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class o3e extends n9d implements hge {
    public final lxd Z(iv7 iv7Var, zwe zweVar) {
        lxd lxdVar;
        Parcel R = R();
        int i = erd.a;
        R.writeStrongBinder(iv7Var);
        R.writeInt(1);
        zweVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            lxdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            lxdVar = queryLocalInterface instanceof lxd ? (lxd) queryLocalInterface : new lxd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return lxdVar;
    }
}
