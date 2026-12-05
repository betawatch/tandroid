// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jgd extends c4 {
    public static final Parcelable.Creator<jgd> CREATOR = new ydd((byte) 15);
    public final int a;
    public final IBinder b;
    public final su2 c;
    public final boolean d;
    public final boolean e;

    public jgd(int i, IBinder iBinder, su2 su2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = su2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object grfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jgd)) {
            return false;
        }
        jgd jgdVar = (jgd) obj;
        if (!this.c.equals(jgdVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            grfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            grfVar = queryLocalInterface instanceof zm5 ? (zm5) queryLocalInterface : new grf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = jgdVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof zm5 ? (zm5) queryLocalInterface2 : new grf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return k3f.a(grfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.f(parcel, 2, this.b);
        q6f.k(parcel, 3, this.c, i);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q6f.s(parcel, r);
    }
}
