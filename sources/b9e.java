// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b9e extends yed implements tle {
    public final y2e Z(kz7 kz7Var, k2f k2fVar) {
        y2e y2eVar;
        Parcel R = R();
        int i = qwd.a;
        R.writeStrongBinder(kz7Var);
        R.writeInt(1);
        k2fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            y2eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            y2eVar = queryLocalInterface instanceof y2e ? (y2e) queryLocalInterface : new y2e(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return y2eVar;
    }
}
