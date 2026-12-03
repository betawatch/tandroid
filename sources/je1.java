// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class je1 extends c4 {
    public final String a;
    public final String b;
    public final omd c;
    public final kt7 d;
    public final boolean e;
    public final boolean f;
    public static final ji6 h = new ji6("CastMediaOptions", null);
    public static final Parcelable.Creator<je1> CREATOR = new kcd((byte) 28);

    public je1(String str, String str2, IBinder iBinder, kt7 kt7Var, boolean z, boolean z2) {
        omd omdVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            omdVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            omdVar = queryLocalInterface instanceof omd ? (omd) queryLocalInterface : new omd(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = omdVar;
        this.d = kt7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        omd omdVar = this.c;
        if (omdVar != null) {
            try {
                Parcel T = omdVar.T(omdVar.R(), 2);
                vo5 T2 = zv7.T(T.readStrongBinder());
                T.recycle();
                if (zv7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", omd.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        omd omdVar = this.c;
        w4f.f(parcel, 4, omdVar == null ? null : omdVar.b);
        w4f.k(parcel, 5, this.d, i);
        w4f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        w4f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        w4f.s(parcel, r);
    }
}
