// default package

import android.os.Parcel;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lhi extends o1g {
    public final thi Z(oz7 oz7Var, fhi fhiVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = cjg.a;
        obtain.writeStrongBinder(oz7Var);
        obtain.writeInt(1);
        fhiVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        thi createFromParcel = T.readInt() == 0 ? null : thi.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
