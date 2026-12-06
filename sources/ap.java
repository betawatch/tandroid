// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ap extends c4 {
    public static final Parcelable.Creator<ap> CREATOR = k41.b;
    public static final ap d;
    public final xr2 a;
    public final boolean b;
    public boolean c;

    static {
        ap apVar = new ap(null, false);
        apVar.c = false;
        d = apVar;
    }

    public ap(xr2 xr2Var, boolean z) {
        this.a = xr2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ap)) {
            return false;
        }
        ap apVar = (ap) obj;
        return o3f.a(this.a, apVar.a) && this.c == apVar.c && this.b == apVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return ez6.o("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u6f.s(parcel, r);
    }
}
