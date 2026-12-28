// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kvg extends o1g implements c8h {
    public final hpg Z(oz7 oz7Var, roh rohVar) {
        hpg hpgVar;
        Parcel R = R();
        int i = bjg.a;
        R.writeStrongBinder(oz7Var);
        R.writeInt(1);
        rohVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            hpgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            hpgVar = queryLocalInterface instanceof hpg ? (hpg) queryLocalInterface : new hpg(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return hpgVar;
    }
}
