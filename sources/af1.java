// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class af1 extends c4 {
    public final String a;
    public final String b;
    public final fhg c;
    public final ky7 d;
    public final boolean e;
    public final boolean f;
    public static final zl6 h = new zl6("CastMediaOptions", null);
    public static final Parcelable.Creator<af1> CREATOR = new f7g((byte) 28);

    public af1(String str, String str2, IBinder iBinder, ky7 ky7Var, boolean z, boolean z2) {
        fhg fhgVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            fhgVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            fhgVar = queryLocalInterface instanceof fhg ? (fhg) queryLocalInterface : new fhg(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = fhgVar;
        this.d = ky7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        fhg fhgVar = this.c;
        if (fhgVar != null) {
            try {
                Parcel T = fhgVar.T(fhgVar.R(), 2);
                pr5 T2 = u08.T(T.readStrongBinder());
                T.recycle();
                if (u08.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", fhg.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        fhg fhgVar = this.c;
        n0i.f(parcel, 4, fhgVar == null ? null : fhgVar.b);
        n0i.k(parcel, 5, this.d, i);
        n0i.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        n0i.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        n0i.s(parcel, r);
    }
}
