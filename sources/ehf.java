// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
