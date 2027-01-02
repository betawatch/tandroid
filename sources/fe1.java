// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fe1 extends e4 {
    public final String a;
    public final String b;
    public final pog c;
    public final pr7 d;
    public final boolean e;
    public final boolean f;
    public static final dg6 h = new dg6("CastMediaOptions", null);
    public static final Parcelable.Creator<fe1> CREATOR = new reg((byte) 28);

    public fe1(String str, String str2, IBinder iBinder, pr7 pr7Var, boolean z, boolean z2) {
        pog pogVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            pogVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            pogVar = queryLocalInterface instanceof pog ? (pog) queryLocalInterface : new pog(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = pogVar;
        this.d = pr7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        pog pogVar = this.c;
        if (pogVar != null) {
            try {
                Parcel T = pogVar.T(pogVar.R(), 2);
                lm5 T2 = xt7.T(T.readStrongBinder());
                T.recycle();
                if (xt7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", pog.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        pog pogVar = this.c;
        c9i.f(parcel, 4, pogVar == null ? null : pogVar.b);
        c9i.k(parcel, 5, this.d, i);
        c9i.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9i.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        c9i.s(parcel, r);
    }
}
