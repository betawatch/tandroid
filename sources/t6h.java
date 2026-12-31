// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class t6h extends ycg implements kjh {
    public final p0h Z(nw7 nw7Var, zzh zzhVar) {
        p0h p0hVar;
        Parcel R = R();
        int i = kug.a;
        R.writeStrongBinder(nw7Var);
        R.writeInt(1);
        zzhVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            p0hVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            p0hVar = queryLocalInterface instanceof p0h ? (p0h) queryLocalInterface : new p0h(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return p0hVar;
    }
}
