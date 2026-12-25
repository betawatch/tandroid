// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oke extends pqd implements fxe {
    public final lee Z(m68 m68Var, vdf vdfVar) {
        lee leeVar;
        Parcel R = R();
        int i = d8e.a;
        R.writeStrongBinder(m68Var);
        R.writeInt(1);
        vdfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            leeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            leeVar = queryLocalInterface instanceof lee ? (lee) queryLocalInterface : new lee(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return leeVar;
    }
}
