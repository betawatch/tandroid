// default package

import android.os.Parcel;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qof extends k8d {
    public final yof Z(eu7 eu7Var, kof kofVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = cqd.a;
        obtain.writeStrongBinder(eu7Var);
        obtain.writeInt(1);
        kofVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        yof createFromParcel = T.readInt() == 0 ? null : yof.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
