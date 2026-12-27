// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ntg extends c4 {
    public static final Parcelable.Creator<ntg> CREATOR = new ltg((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public ntg(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ntg.class != obj.getClass()) {
            return false;
        }
        ntg ntgVar = (ntg) obj;
        return this.a == ntgVar.a && this.b == ntgVar.b && this.c.equals(ntgVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return w50.k(sw2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        g6h.l(parcel, 4, this.c);
        g6h.s(parcel, r);
    }
}
