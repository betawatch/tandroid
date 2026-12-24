// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class v0f extends c4 {
    public static final Parcelable.Creator<v0f> CREATOR = new t0f((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public v0f(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v0f.class != obj.getClass()) {
            return false;
        }
        v0f v0fVar = (v0f) obj;
        return this.a == v0fVar.a && this.b == v0fVar.b && this.c.equals(v0fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return o40.l(xu2.n("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        vcf.l(parcel, 4, this.c);
        vcf.s(parcel, r);
    }
}
