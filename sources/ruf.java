// default package

import android.os.Parcel;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ruf extends led {
    public final zuf Z(ez7 ez7Var, luf lufVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = dwd.a;
        obtain.writeStrongBinder(ez7Var);
        obtain.writeInt(1);
        lufVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        zuf createFromParcel = T.readInt() == 0 ? null : zuf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
