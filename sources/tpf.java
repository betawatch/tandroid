// default package

import android.os.Parcel;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
