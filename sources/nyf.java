// default package

import android.os.Parcel;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class nyf extends iid {
    public final vyf Z(o08 o08Var, hyf hyfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = c0e.a;
        obtain.writeStrongBinder(o08Var);
        obtain.writeInt(1);
        hyfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        vyf createFromParcel = T.readInt() == 0 ? null : vyf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
