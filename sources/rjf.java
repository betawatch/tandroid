// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rjf extends add implements wjf {
    public final pjf Z(uy7 uy7Var, ekf ekfVar) {
        pjf pjfVar;
        Parcel R = R();
        int i = rud.a;
        R.writeStrongBinder(uy7Var);
        R.writeInt(1);
        ekfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            pjfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            pjfVar = queryLocalInterface instanceof pjf ? (pjf) queryLocalInterface : new pjf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return pjfVar;
    }
}
