// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class n8e extends led implements fle {
    public final k2e Z(ez7 ez7Var, w1f w1fVar) {
        k2e k2eVar;
        Parcel R = R();
        int i = cwd.a;
        R.writeStrongBinder(ez7Var);
        R.writeInt(1);
        w1fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            k2eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            k2eVar = queryLocalInterface instanceof k2e ? (k2e) queryLocalInterface : new k2e(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return k2eVar;
    }
}
