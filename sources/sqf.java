// default package

import android.os.Parcel;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sqf extends mad {
    public final arf Z(zv7 zv7Var, mqf mqfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = fsd.a;
        obtain.writeStrongBinder(zv7Var);
        obtain.writeInt(1);
        mqfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        arf createFromParcel = T.readInt() == 0 ? null : arf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
