// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t0e extends s6d implements lde {
    public final qud Z(ws7 ws7Var, eue eueVar) {
        qud qudVar;
        Parcel R = R();
        int i = jod.a;
        R.writeStrongBinder(ws7Var);
        R.writeInt(1);
        eueVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            qudVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            qudVar = queryLocalInterface instanceof qud ? (qud) queryLocalInterface : new qud(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return qudVar;
    }
}
