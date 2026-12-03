// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class p4e extends nad implements hhe {
    public final myd Z(zv7 zv7Var, yxe yxeVar) {
        myd mydVar;
        Parcel R = R();
        int i = fsd.a;
        R.writeStrongBinder(zv7Var);
        R.writeInt(1);
        yxeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            mydVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            mydVar = queryLocalInterface instanceof myd ? (myd) queryLocalInterface : new myd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return mydVar;
    }
}
