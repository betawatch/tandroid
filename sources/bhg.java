// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bhg extends e4 {
    public static final Parcelable.Creator<bhg> CREATOR = new reg((byte) 15);
    public final int a;
    public final IBinder b;
    public final ks2 c;
    public final boolean d;
    public final boolean e;

    public bhg(int i, IBinder iBinder, ks2 ks2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = ks2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object iriVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bhg)) {
            return false;
        }
        bhg bhgVar = (bhg) obj;
        if (!this.c.equals(bhgVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            iriVar = null;
        } else {
            int i = h5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            iriVar = queryLocalInterface instanceof hk5 ? (hk5) queryLocalInterface : new iri(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = bhgVar.b;
        if (iBinder2 != null) {
            int i2 = h5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof hk5 ? (hk5) queryLocalInterface2 : new iri(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return y5i.a(iriVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.f(parcel, 2, this.b);
        c9i.k(parcel, 3, this.c, i);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9i.s(parcel, r);
    }
}
