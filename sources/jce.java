// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jce extends iid implements cpe {
    public final h6e Z(o08 o08Var, s5f s5fVar) {
        h6e h6eVar;
        Parcel R = R();
        int i = a0e.a;
        R.writeStrongBinder(o08Var);
        R.writeInt(1);
        s5fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            h6eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            h6eVar = queryLocalInterface instanceof h6e ? (h6e) queryLocalInterface : new h6e(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return h6eVar;
    }
}
