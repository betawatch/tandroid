// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jyf extends yrd implements nyf {
    public final hyf Z(a78 a78Var, vyf vyfVar) {
        hyf hyfVar;
        Parcel R = R();
        int i = m9e.a;
        R.writeStrongBinder(a78Var);
        R.writeInt(1);
        vyfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            hyfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            hyfVar = queryLocalInterface instanceof hyf ? (hyf) queryLocalInterface : new hyf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return hyfVar;
    }
}
