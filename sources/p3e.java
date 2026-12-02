// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class p3e extends o9d implements ige {
    public final mxd Z(jv7 jv7Var, axe axeVar) {
        mxd mxdVar;
        Parcel R = R();
        int i = frd.a;
        R.writeStrongBinder(jv7Var);
        R.writeInt(1);
        axeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            mxdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            mxdVar = queryLocalInterface instanceof mxd ? (mxd) queryLocalInterface : new mxd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return mxdVar;
    }
}
