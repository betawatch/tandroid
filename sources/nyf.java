// default package

import android.os.Parcel;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
