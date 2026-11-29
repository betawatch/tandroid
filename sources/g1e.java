// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g1e extends e7d implements zde {
    public final cvd Z(gt7 gt7Var, que queVar) {
        cvd cvdVar;
        Parcel R = R();
        int i = vod.a;
        R.writeStrongBinder(gt7Var);
        R.writeInt(1);
        queVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            cvdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            cvdVar = queryLocalInterface instanceof cvd ? (cvd) queryLocalInterface : new cvd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return cvdVar;
    }
}
