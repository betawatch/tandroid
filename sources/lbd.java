// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lbd extends c4 {
    public static final Parcelable.Creator<lbd> CREATOR = new b9d((byte) 15);
    public final int a;
    public final IBinder b;
    public final cu2 c;
    public final boolean d;
    public final boolean e;

    public lbd(int i, IBinder iBinder, cu2 cu2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = cu2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object jmfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lbd)) {
            return false;
        }
        lbd lbdVar = (lbd) obj;
        if (!this.c.equals(lbdVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            jmfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            jmfVar = queryLocalInterface instanceof qk5 ? (qk5) queryLocalInterface : new jmf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = lbdVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof qk5 ? (qk5) queryLocalInterface2 : new jmf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return fye.a(jmfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.f(parcel, 2, this.b);
        m1f.k(parcel, 3, this.c, i);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m1f.s(parcel, r);
    }
}
