// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class d5g extends ebf implements uhg {
    public final azf Z(v68 v68Var, kyg kygVar) {
        azf azfVar;
        Parcel R = R();
        int i = tsf.a;
        R.writeStrongBinder(v68Var);
        R.writeInt(1);
        kygVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            azfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            azfVar = queryLocalInterface instanceof azf ? (azf) queryLocalInterface : new azf(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return azfVar;
    }
}
