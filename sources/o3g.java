// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o3g extends p9f implements fgg {
    public final lxf Z(h68 h68Var, vwg vwgVar) {
        lxf lxfVar;
        Parcel R = R();
        int i = erf.a;
        R.writeStrongBinder(h68Var);
        R.writeInt(1);
        vwgVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            lxfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            lxfVar = queryLocalInterface instanceof lxf ? (lxf) queryLocalInterface : new lxf(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return lxfVar;
    }
}
