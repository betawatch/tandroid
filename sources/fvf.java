// default package

import android.os.Parcel;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fvf extends yed {
    public final nvf Z(kz7 kz7Var, zuf zufVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = rwd.a;
        obtain.writeStrongBinder(kz7Var);
        obtain.writeInt(1);
        zufVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        nvf createFromParcel = T.readInt() == 0 ? null : nvf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
