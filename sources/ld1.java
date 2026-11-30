// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ld1 extends c4 {
    public final String a;
    public final String b;
    public final sid c;
    public final kq7 d;
    public final boolean e;
    public final boolean f;
    public static final mf6 h = new mf6("CastMediaOptions", null);
    public static final Parcelable.Creator<ld1> CREATOR = new p8d((byte) 28);

    public ld1(String str, String str2, IBinder iBinder, kq7 kq7Var, boolean z, boolean z2) {
        sid sidVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            sidVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            sidVar = queryLocalInterface instanceof sid ? (sid) queryLocalInterface : new sid(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = sidVar;
        this.d = kq7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        sid sidVar = this.c;
        if (sidVar != null) {
            try {
                Parcel T = sidVar.T(sidVar.R(), 2);
                zl5 T2 = ws7.T(T.readStrongBinder());
                T.recycle();
                if (ws7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", sid.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        sid sidVar = this.c;
        a1f.f(parcel, 4, sidVar == null ? null : sidVar.b);
        a1f.k(parcel, 5, this.d, i);
        a1f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        a1f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        a1f.s(parcel, r);
    }
}
