// default package

import android.os.Parcel;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tpf extends o9d {
    public final bqf Z(jv7 jv7Var, npf npfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = grd.a;
        obtain.writeStrongBinder(jv7Var);
        obtain.writeInt(1);
        npfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        bqf createFromParcel = T.readInt() == 0 ? null : bqf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
