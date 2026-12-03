// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
