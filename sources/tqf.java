// default package

import android.os.Parcel;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class tqf extends nad {
    public final brf Z(zv7 zv7Var, nqf nqfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = gsd.a;
        obtain.writeStrongBinder(zv7Var);
        obtain.writeInt(1);
        nqfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        brf createFromParcel = T.readInt() == 0 ? null : brf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
