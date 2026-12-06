// default package

import android.os.Parcel;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nsf extends hcd {
    public final vsf Z(px7 px7Var, hsf hsfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = aud.a;
        obtain.writeStrongBinder(px7Var);
        obtain.writeInt(1);
        hsfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        vsf createFromParcel = T.readInt() == 0 ? null : vsf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
