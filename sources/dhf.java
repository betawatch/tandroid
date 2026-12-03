// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class dhf extends mad implements ihf {
    public final bhf Z(zv7 zv7Var, qhf qhfVar) {
        bhf bhfVar;
        Parcel R = R();
        int i = esd.a;
        R.writeStrongBinder(zv7Var);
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
