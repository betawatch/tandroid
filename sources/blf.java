// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class blf extends led implements glf {
    public final zkf Z(ez7 ez7Var, olf olfVar) {
        zkf zkfVar;
        Parcel R = R();
        int i = cwd.a;
        R.writeStrongBinder(ez7Var);
        R.writeInt(1);
        olfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            zkfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            zkfVar = queryLocalInterface instanceof zkf ? (zkf) queryLocalInterface : new zkf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return zkfVar;
    }
}
