// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class phh extends ebf implements uhh {
    public final nhh Z(v68 v68Var, bih bihVar) {
        nhh nhhVar;
        Parcel R = R();
        int i = tsf.a;
        R.writeStrongBinder(v68Var);
        R.writeInt(1);
        bihVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            nhhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            nhhVar = queryLocalInterface instanceof nhh ? (nhh) queryLocalInterface : new nhh(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return nhhVar;
    }
}
