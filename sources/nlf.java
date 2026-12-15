// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nlf extends wed implements slf {
    public final llf Z(iz7 iz7Var, amf amfVar) {
        llf llfVar;
        Parcel R = R();
        int i = owd.a;
        R.writeStrongBinder(iz7Var);
        R.writeInt(1);
        amfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            llfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            llfVar = queryLocalInterface instanceof llf ? (llf) queryLocalInterface : new llf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return llfVar;
    }
}
