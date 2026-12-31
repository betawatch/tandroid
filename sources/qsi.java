// default package

import android.os.Parcel;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qsi extends ycg {
    public final ysi Z(nw7 nw7Var, ksi ksiVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = lug.a;
        obtain.writeStrongBinder(nw7Var);
        obtain.writeInt(1);
        ksiVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        ysi createFromParcel = T.readInt() == 0 ? null : ysi.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
