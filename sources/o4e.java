// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class o4e extends mad implements ghe {
    public final lyd Z(zv7 zv7Var, xxe xxeVar) {
        lyd lydVar;
        Parcel R = R();
        int i = esd.a;
        R.writeStrongBinder(zv7Var);
        R.writeInt(1);
        xxeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            lydVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            lydVar = queryLocalInterface instanceof lyd ? (lyd) queryLocalInterface : new lyd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return lydVar;
    }
}
