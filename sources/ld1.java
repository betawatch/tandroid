// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ld1 extends c4 {
    public final String a;
    public final String b;
    public final kkd c;
    public final rr7 d;
    public final boolean e;
    public final boolean f;
    public static final rg6 h = new rg6("CastMediaOptions", null);
    public static final Parcelable.Creator<ld1> CREATOR = new had((byte) 28);

    public ld1(String str, String str2, IBinder iBinder, rr7 rr7Var, boolean z, boolean z2) {
        kkd kkdVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            kkdVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            kkdVar = queryLocalInterface instanceof kkd ? (kkd) queryLocalInterface : new kkd(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = kkdVar;
        this.d = rr7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        kkd kkdVar = this.c;
        if (kkdVar != null) {
            try {
                Parcel T = kkdVar.T(kkdVar.R(), 2);
                dn5 T2 = eu7.T(T.readStrongBinder());
                T.recycle();
                if (eu7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", kkd.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        kkd kkdVar = this.c;
        u2f.f(parcel, 4, kkdVar == null ? null : kkdVar.b);
        u2f.k(parcel, 5, this.d, i);
        u2f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u2f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        u2f.s(parcel, r);
    }
}
