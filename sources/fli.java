// default package

import android.os.Parcel;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fli extends i5g {
    public final nli Z(u08 u08Var, zki zkiVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = wmg.a;
        obtain.writeStrongBinder(u08Var);
        obtain.writeInt(1);
        zkiVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        nli createFromParcel = T.readInt() == 0 ? null : nli.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
