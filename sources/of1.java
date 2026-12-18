// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class of1 extends c4 {
    public final String a;
    public final String b;
    public final i1e c;
    public final b38 d;
    public final boolean e;
    public final boolean f;
    public static final jq6 h = new jq6("CastMediaOptions", null);
    public static final Parcelable.Creator<of1> CREATOR = new ird((byte) 28);

    public of1(String str, String str2, IBinder iBinder, b38 b38Var, boolean z, boolean z2) {
        i1e i1eVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            i1eVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            i1eVar = queryLocalInterface instanceof i1e ? (i1e) queryLocalInterface : new i1e(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = i1eVar;
        this.d = b38Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        i1e i1eVar = this.c;
        if (i1eVar != null) {
            try {
                Parcel T = i1eVar.T(i1eVar.R(), 2);
                ew5 T2 = l58.T(T.readStrongBinder());
                T.recycle();
                if (l58.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", i1e.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        i1e i1eVar = this.c;
        hkf.f(parcel, 4, i1eVar == null ? null : i1eVar.b);
        hkf.k(parcel, 5, this.d, i);
        hkf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        hkf.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        hkf.s(parcel, r);
    }
}
