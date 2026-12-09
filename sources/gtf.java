// default package

import android.os.Parcel;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gtf extends add {
    public final otf Z(uy7 uy7Var, atf atfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = sud.a;
        obtain.writeStrongBinder(uy7Var);
        obtain.writeInt(1);
        atfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        otf createFromParcel = T.readInt() == 0 ? null : otf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
