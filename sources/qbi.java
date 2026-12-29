// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qbi extends i5g implements vbi {
    public final obi Z(u08 u08Var, dci dciVar) {
        obi obiVar;
        Parcel R = R();
        int i = vmg.a;
        R.writeStrongBinder(u08Var);
        R.writeInt(1);
        dciVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            obiVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            obiVar = queryLocalInterface instanceof obi ? (obi) queryLocalInterface : new obi(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return obiVar;
    }
}
