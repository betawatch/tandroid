// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class plf extends yed implements ulf {
    public final nlf Z(kz7 kz7Var, cmf cmfVar) {
        nlf nlfVar;
        Parcel R = R();
        int i = qwd.a;
        R.writeStrongBinder(kz7Var);
        R.writeInt(1);
        cmfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            nlfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            nlfVar = queryLocalInterface instanceof nlf ? (nlf) queryLocalInterface : new nlf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return nlfVar;
    }
}
