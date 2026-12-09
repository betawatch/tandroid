// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c7e extends add implements uje {
    public final y0e Z(uy7 uy7Var, m0f m0fVar) {
        y0e y0eVar;
        Parcel R = R();
        int i = rud.a;
        R.writeStrongBinder(uy7Var);
        R.writeInt(1);
        m0fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            y0eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            y0eVar = queryLocalInterface instanceof y0e ? (y0e) queryLocalInterface : new y0e(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return y0eVar;
    }
}
