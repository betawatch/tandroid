// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class m2e extends k8d implements ffe {
    public final iwd Z(eu7 eu7Var, xve xveVar) {
        iwd iwdVar;
        Parcel R = R();
        int i = bqd.a;
        R.writeStrongBinder(eu7Var);
        R.writeInt(1);
        xveVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            iwdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            iwdVar = queryLocalInterface instanceof iwd ? (iwd) queryLocalInterface : new iwd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return iwdVar;
    }
}
