// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ehf extends nad implements jhf {
    public final chf Z(zv7 zv7Var, rhf rhfVar) {
        chf chfVar;
        Parcel R = R();
        int i = fsd.a;
        R.writeStrongBinder(zv7Var);
        R.writeInt(1);
        rhfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            chfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            chfVar = queryLocalInterface instanceof chf ? (chf) queryLocalInterface : new chf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return chfVar;
    }
}
