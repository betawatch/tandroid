// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class axf extends pqd implements exf {
    public final ywf Z(m68 m68Var, mxf mxfVar) {
        ywf ywfVar;
        Parcel R = R();
        int i = d8e.a;
        R.writeStrongBinder(m68Var);
        R.writeInt(1);
        mxfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ywfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            ywfVar = queryLocalInterface instanceof ywf ? (ywf) queryLocalInterface : new ywf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return ywfVar;
    }
}
