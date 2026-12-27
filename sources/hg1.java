// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hg1 extends c4 {
    public final String a;
    public final String b;
    public final olf c;
    public final w38 d;
    public final boolean e;
    public final boolean f;
    public static final jr6 h = new jr6("CastMediaOptions", null);
    public static final Parcelable.Creator<hg1> CREATOR = new mbf((byte) 28);

    public hg1(String str, String str2, IBinder iBinder, w38 w38Var, boolean z, boolean z2) {
        olf olfVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            olfVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            olfVar = queryLocalInterface instanceof olf ? (olf) queryLocalInterface : new olf(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = olfVar;
        this.d = w38Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        olf olfVar = this.c;
        if (olfVar != null) {
            try {
                Parcel T = olfVar.T(olfVar.R(), 2);
                ax5 T2 = h68.T(T.readStrongBinder());
                T.recycle();
                if (h68.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", olf.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        olf olfVar = this.c;
        s4h.f(parcel, 4, olfVar == null ? null : olfVar.b);
        s4h.k(parcel, 5, this.d, i);
        s4h.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        s4h.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        s4h.s(parcel, r);
    }
}
