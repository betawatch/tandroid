// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class og1 extends c4 {
    public final String a;
    public final String b;
    public final w3e c;
    public final p48 d;
    public final boolean e;
    public final boolean f;
    public static final sr6 h = new sr6("CastMediaOptions", null);
    public static final Parcelable.Creator<og1> CREATOR = new vtd((byte) 28);

    public og1(String str, String str2, IBinder iBinder, p48 p48Var, boolean z, boolean z2) {
        w3e w3eVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            w3eVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            w3eVar = queryLocalInterface instanceof w3e ? (w3e) queryLocalInterface : new w3e(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = w3eVar;
        this.d = p48Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        w3e w3eVar = this.c;
        if (w3eVar != null) {
            try {
                Parcel T = w3eVar.T(w3eVar.R(), 2);
                lx5 T2 = a78.T(T.readStrongBinder());
                T.recycle();
                if (a78.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", w3e.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        w3e w3eVar = this.c;
        umf.f(parcel, 4, w3eVar == null ? null : w3eVar.b);
        umf.k(parcel, 5, this.d, i);
        umf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        umf.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        umf.s(parcel, r);
    }
}
