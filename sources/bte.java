// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bte extends c4 {
    public static final Parcelable.Creator<bte> CREATOR = new zse((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public bte(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bte.class != obj.getClass()) {
            return false;
        }
        bte bteVar = (bte) obj;
        return this.a == bteVar.a && this.b == bteVar.b && this.c.equals(bteVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return z00.k(wt2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        w4f.l(parcel, 4, this.c);
        w4f.s(parcel, r);
    }
}
