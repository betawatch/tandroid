// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jjf extends tcd implements ojf {
    public final hjf Z(hy7 hy7Var, wjf wjfVar) {
        hjf hjfVar;
        Parcel R = R();
        int i = lud.a;
        R.writeStrongBinder(hy7Var);
        R.writeInt(1);
        wjfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            hjfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            hjfVar = queryLocalInterface instanceof hjf ? (hjf) queryLocalInterface : new hjf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return hjfVar;
    }
}
