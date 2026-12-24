// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pmd extends c4 {
    public static final Parcelable.Creator<pmd> CREATOR = new fkd((byte) 15);
    public final int a;
    public final IBinder b;
    public final kv2 c;
    public final boolean d;
    public final boolean e;

    public pmd(int i, IBinder iBinder, kv2 kv2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = kv2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object mxfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pmd)) {
            return false;
        }
        pmd pmdVar = (pmd) obj;
        if (!this.c.equals(pmdVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            mxfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            mxfVar = queryLocalInterface instanceof tp5 ? (tp5) queryLocalInterface : new mxf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = pmdVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof tp5 ? (tp5) queryLocalInterface2 : new mxf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return p9f.a(mxfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.f(parcel, 2, this.b);
        vcf.k(parcel, 3, this.c, i);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        vcf.s(parcel, r);
    }
}
