// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dji extends ycg implements iji {
    public final bji Z(nw7 nw7Var, qji qjiVar) {
        bji bjiVar;
        Parcel R = R();
        int i = kug.a;
        R.writeStrongBinder(nw7Var);
        R.writeInt(1);
        qjiVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            bjiVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            bjiVar = queryLocalInterface instanceof bji ? (bji) queryLocalInterface : new bji(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return bjiVar;
    }
}
