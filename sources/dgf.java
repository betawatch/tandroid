// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dgf extends n9d implements igf {
    public final bgf Z(iv7 iv7Var, qgf qgfVar) {
        bgf bgfVar;
        Parcel R = R();
        int i = erd.a;
        R.writeStrongBinder(iv7Var);
        R.writeInt(1);
        qgfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            bgfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            bgfVar = queryLocalInterface instanceof bgf ? (bgf) queryLocalInterface : new bgf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return bgfVar;
    }
}
