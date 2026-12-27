// default package

import android.os.Parcel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pph extends p9f {
    public final xph Z(h68 h68Var, jph jphVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = frf.a;
        obtain.writeStrongBinder(h68Var);
        obtain.writeInt(1);
        jphVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        xph createFromParcel = T.readInt() == 0 ? null : xph.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
