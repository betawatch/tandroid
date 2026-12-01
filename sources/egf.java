// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class egf extends o9d implements jgf {
    public final cgf Z(jv7 jv7Var, rgf rgfVar) {
        cgf cgfVar;
        Parcel R = R();
        int i = frd.a;
        R.writeStrongBinder(jv7Var);
        R.writeInt(1);
        rgfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            cgfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            cgfVar = queryLocalInterface instanceof cgf ? (cgf) queryLocalInterface : new cgf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return cgfVar;
    }
}
