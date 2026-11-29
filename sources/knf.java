// default package

import android.os.Parcel;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class knf extends e7d {
    public final snf Z(gt7 gt7Var, enf enfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = wod.a;
        obtain.writeStrongBinder(gt7Var);
        obtain.writeInt(1);
        enfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        snf createFromParcel = T.readInt() == 0 ? null : snf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
