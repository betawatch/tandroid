// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class j6e extends hcd implements bje {
    public final f0e Z(px7 px7Var, sze szeVar) {
        f0e f0eVar;
        Parcel R = R();
        int i = ztd.a;
        R.writeStrongBinder(px7Var);
        R.writeInt(1);
        szeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            f0eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            f0eVar = queryLocalInterface instanceof f0e ? (f0e) queryLocalInterface : new f0e(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return f0eVar;
    }
}
