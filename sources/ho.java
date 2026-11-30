// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ho extends c4 {
    public static final Parcelable.Creator<ho> CREATOR = h31.b;
    public static final ho d;
    public final lq2 a;
    public final boolean b;
    public boolean c;

    static {
        ho hoVar = new ho(null, false);
        hoVar.c = false;
        d = hoVar;
    }

    public ho(lq2 lq2Var, boolean z) {
        this.a = lq2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ho)) {
            return false;
        }
        ho hoVar = (ho) obj;
        return txe.a(this.a, hoVar.a) && this.c == hoVar.c && this.b == hoVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return uv6.o("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        a1f.s(parcel, r);
    }
}
