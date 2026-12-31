// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class le1 extends e4 {
    public final String a;
    public final String b;
    public final uog c;
    public final cu7 d;
    public final boolean e;
    public final boolean f;
    public static final ii6 h = new ii6("CastMediaOptions", null);
    public static final Parcelable.Creator<le1> CREATOR = new veg((byte) 28);

    public le1(String str, String str2, IBinder iBinder, cu7 cu7Var, boolean z, boolean z2) {
        uog uogVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            uogVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            uogVar = queryLocalInterface instanceof uog ? (uog) queryLocalInterface : new uog(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = uogVar;
        this.d = cu7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        uog uogVar = this.c;
        if (uogVar != null) {
            try {
                Parcel T = uogVar.T(uogVar.R(), 2);
                jo5 T2 = nw7.T(T.readStrongBinder());
                T.recycle();
                if (nw7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", uog.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        uog uogVar = this.c;
        o8i.f(parcel, 4, uogVar == null ? null : uogVar.b);
        o8i.k(parcel, 5, this.d, i);
        o8i.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o8i.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        o8i.s(parcel, r);
    }
}
