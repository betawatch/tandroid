// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o4e extends mad implements ghe {
    public final lyd Z(yv7 yv7Var, xxe xxeVar) {
        lyd lydVar;
        Parcel R = R();
        int i = esd.a;
        R.writeStrongBinder(yv7Var);
        R.writeInt(1);
        xxeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            lydVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            lydVar = queryLocalInterface instanceof lyd ? (lyd) queryLocalInterface : new lyd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return lydVar;
    }
}
