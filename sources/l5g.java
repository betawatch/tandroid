// default package

import android.os.Parcel;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l5g extends kpd {
    public final t5g Z(l58 l58Var, f5g f5gVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = y6e.a;
        obtain.writeStrongBinder(l58Var);
        obtain.writeInt(1);
        f5gVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        t5g createFromParcel = T.readInt() == 0 ? null : t5g.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
