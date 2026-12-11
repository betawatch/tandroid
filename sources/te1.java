// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class te1 extends c4 {
    public final String a;
    public final String b;
    public final uod c;
    public final xv7 d;
    public final boolean e;
    public final boolean f;
    public static final dk6 h = new dk6("CastMediaOptions", null);
    public static final Parcelable.Creator<te1> CREATOR = new qed((byte) 28);

    public te1(String str, String str2, IBinder iBinder, xv7 xv7Var, boolean z, boolean z2) {
        uod uodVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            uodVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            uodVar = queryLocalInterface instanceof uod ? (uod) queryLocalInterface : new uod(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = uodVar;
        this.d = xv7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        uod uodVar = this.c;
        if (uodVar != null) {
            try {
                Parcel T = uodVar.T(uodVar.R(), 2);
                mq5 T2 = hy7.T(T.readStrongBinder());
                T.recycle();
                if (hy7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", uod.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        uod uodVar = this.c;
        i7f.f(parcel, 4, uodVar == null ? null : uodVar.b);
        i7f.k(parcel, 5, this.d, i);
        i7f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        i7f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        i7f.s(parcel, r);
    }
}
