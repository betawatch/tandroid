// default package

import android.os.Parcel;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sqf extends mad {
    public final arf Z(yv7 yv7Var, mqf mqfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = fsd.a;
        obtain.writeStrongBinder(yv7Var);
        obtain.writeInt(1);
        mqfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        arf createFromParcel = T.readInt() == 0 ? null : arf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
