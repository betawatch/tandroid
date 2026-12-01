// default package

import android.os.Parcel;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
