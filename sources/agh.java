// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class agh extends p9f implements fgh {
    public final yfh Z(h68 h68Var, ngh nghVar) {
        yfh yfhVar;
        Parcel R = R();
        int i = erf.a;
        R.writeStrongBinder(h68Var);
        R.writeInt(1);
        nghVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            yfhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            yfhVar = queryLocalInterface instanceof yfh ? (yfh) queryLocalInterface : new yfh(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return yfhVar;
    }
}
