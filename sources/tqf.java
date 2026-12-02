// default package

import android.os.Parcel;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tqf extends nad {
    public final brf Z(zv7 zv7Var, nqf nqfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = gsd.a;
        obtain.writeStrongBinder(zv7Var);
        obtain.writeInt(1);
        nqfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        brf createFromParcel = T.readInt() == 0 ? null : brf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
