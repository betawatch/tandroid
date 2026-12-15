// default package

import android.os.Parcel;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bvf extends ued {
    public final jvf Z(hz7 hz7Var, vuf vufVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = nwd.a;
        obtain.writeStrongBinder(hz7Var);
        obtain.writeInt(1);
        vufVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        jvf createFromParcel = T.readInt() == 0 ? null : jvf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
