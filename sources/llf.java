// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class llf extends ued implements qlf {
    public final jlf Z(hz7 hz7Var, ylf ylfVar) {
        jlf jlfVar;
        Parcel R = R();
        int i = mwd.a;
        R.writeStrongBinder(hz7Var);
        R.writeInt(1);
        ylfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            jlfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            jlfVar = queryLocalInterface instanceof jlf ? (jlf) queryLocalInterface : new jlf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return jlfVar;
    }
}
