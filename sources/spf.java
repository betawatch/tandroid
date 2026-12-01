// default package

import android.os.Parcel;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class spf extends n9d {
    public final aqf Z(iv7 iv7Var, mpf mpfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = frd.a;
        obtain.writeStrongBinder(iv7Var);
        obtain.writeInt(1);
        mpfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        aqf createFromParcel = T.readInt() == 0 ? null : aqf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
