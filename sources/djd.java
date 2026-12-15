// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class djd extends c4 {
    public static final Parcelable.Creator<djd> CREATOR = new rgd((byte) 15);
    public final int a;
    public final IBinder b;
    public final mv2 c;
    public final boolean d;
    public final boolean e;

    public djd(int i, IBinder iBinder, mv2 mv2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = mv2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object aufVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djd)) {
            return false;
        }
        djd djdVar = (djd) obj;
        if (!this.c.equals(djdVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            aufVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            aufVar = queryLocalInterface instanceof fp5 ? (fp5) queryLocalInterface : new auf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = djdVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof fp5 ? (fp5) queryLocalInterface2 : new auf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return h6f.a(aufVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.f(parcel, 2, this.b);
        m9f.k(parcel, 3, this.c, i);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m9f.s(parcel, r);
    }
}
