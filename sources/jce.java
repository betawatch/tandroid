// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jce extends iid implements cpe {
    public final h6e Z(o08 o08Var, t5f t5fVar) {
        h6e h6eVar;
        Parcel R = R();
        int i = a0e.a;
        R.writeStrongBinder(o08Var);
        R.writeInt(1);
        t5fVar.writeToParcel(R, 0);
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
