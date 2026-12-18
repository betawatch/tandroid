// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hje extends kpd implements awe {
    public final dde Z(l58 l58Var, rcf rcfVar) {
        dde ddeVar;
        Parcel R = R();
        int i = x6e.a;
        R.writeStrongBinder(l58Var);
        R.writeInt(1);
        rcfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ddeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            ddeVar = queryLocalInterface instanceof dde ? (dde) queryLocalInterface : new dde(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return ddeVar;
    }
}
