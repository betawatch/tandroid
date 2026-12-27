// default package

import android.os.Parcel;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class erh extends ebf {
    public final mrh Z(v68 v68Var, yqh yqhVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = usf.a;
        obtain.writeStrongBinder(v68Var);
        obtain.writeInt(1);
        yqhVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        mrh createFromParcel = T.readInt() == 0 ? null : mrh.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
