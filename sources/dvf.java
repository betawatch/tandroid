// default package

import android.os.Parcel;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dvf extends wed {
    public final lvf Z(iz7 iz7Var, xuf xufVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = pwd.a;
        obtain.writeStrongBinder(iz7Var);
        obtain.writeInt(1);
        xufVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        lvf createFromParcel = T.readInt() == 0 ? null : lvf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
