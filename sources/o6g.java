// default package

import android.os.Parcel;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o6g extends pqd {
    public final w6g Z(m68 m68Var, i6g i6gVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = e8e.a;
        obtain.writeStrongBinder(m68Var);
        obtain.writeInt(1);
        i6gVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        w6g createFromParcel = T.readInt() == 0 ? null : w6g.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
