// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bff extends k8d implements gff {
    public final zef Z(eu7 eu7Var, off offVar) {
        zef zefVar;
        Parcel R = R();
        int i = bqd.a;
        R.writeStrongBinder(eu7Var);
        R.writeInt(1);
        offVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            zefVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            zefVar = queryLocalInterface instanceof zef ? (zef) queryLocalInterface : new zef(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return zefVar;
    }
}
