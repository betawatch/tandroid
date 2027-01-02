// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m6h extends ucg implements djh {
    public final i0h Z(xt7 xt7Var, szh szhVar) {
        i0h i0hVar;
        Parcel R = R();
        int i = dug.a;
        R.writeStrongBinder(xt7Var);
        R.writeInt(1);
        szhVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            i0hVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            i0hVar = queryLocalInterface instanceof i0h ? (i0h) queryLocalInterface : new i0h(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return i0hVar;
    }
}
