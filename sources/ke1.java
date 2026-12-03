// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ke1 extends c4 {
    public final String a;
    public final String b;
    public final nmd c;
    public final kt7 d;
    public final boolean e;
    public final boolean f;
    public static final ki6 h = new ki6("CastMediaOptions", null);
    public static final Parcelable.Creator<ke1> CREATOR = new jcd((byte) 28);

    public ke1(String str, String str2, IBinder iBinder, kt7 kt7Var, boolean z, boolean z2) {
        nmd nmdVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            nmdVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            nmdVar = queryLocalInterface instanceof nmd ? (nmd) queryLocalInterface : new nmd(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = nmdVar;
        this.d = kt7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        nmd nmdVar = this.c;
        if (nmdVar != null) {
            try {
                Parcel T = nmdVar.T(nmdVar.R(), 2);
                wo5 T2 = zv7.T(T.readStrongBinder());
                T.recycle();
                if (zv7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", nmd.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        nmd nmdVar = this.c;
        v4f.f(parcel, 4, nmdVar == null ? null : nmdVar.b);
        v4f.k(parcel, 5, this.d, i);
        v4f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        v4f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        v4f.s(parcel, r);
    }
}
