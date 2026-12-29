// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fzg extends i5g implements wbh {
    public final btg Z(u08 u08Var, lsh lshVar) {
        btg btgVar;
        Parcel R = R();
        int i = vmg.a;
        R.writeStrongBinder(u08Var);
        R.writeInt(1);
        lshVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            btgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            btgVar = queryLocalInterface instanceof btg ? (btg) queryLocalInterface : new btg(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return btgVar;
    }
}
