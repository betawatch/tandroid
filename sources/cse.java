// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class cse extends c4 {
    public static final Parcelable.Creator<cse> CREATOR = new ase((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public cse(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cse.class != obj.getClass()) {
            return false;
        }
        cse cseVar = (cse) obj;
        return this.a == cseVar.a && this.b == cseVar.b && this.c.equals(cseVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return m00.k(et2.o("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        y3f.l(parcel, 4, this.c);
        y3f.s(parcel, r);
    }
}
