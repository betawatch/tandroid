// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ued extends c4 {
    public static final Parcelable.Creator<ued> CREATOR = new kcd((byte) 15);
    public final int a;
    public final IBinder b;
    public final ru2 c;
    public final boolean d;
    public final boolean e;

    public ued(int i, IBinder iBinder, ru2 ru2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = ru2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object spfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ued)) {
            return false;
        }
        ued uedVar = (ued) obj;
        if (!this.c.equals(uedVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            spfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            spfVar = queryLocalInterface instanceof rm5 ? (rm5) queryLocalInterface : new spf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = uedVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof rm5 ? (rm5) queryLocalInterface2 : new spf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return q1f.a(spfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.f(parcel, 2, this.b);
        w4f.k(parcel, 3, this.c, i);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        w4f.s(parcel, r);
    }
}
