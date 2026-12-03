// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dhf extends mad implements ihf {
    public final bhf Z(yv7 yv7Var, qhf qhfVar) {
        bhf bhfVar;
        Parcel R = R();
        int i = esd.a;
        R.writeStrongBinder(yv7Var);
        R.writeInt(1);
        qhfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            bhfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            bhfVar = queryLocalInterface instanceof bhf ? (bhf) queryLocalInterface : new bhf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return bhfVar;
    }
}
