// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ove extends c4 {
    public static final Parcelable.Creator<ove> CREATOR = new mve((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public ove(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ove.class != obj.getClass()) {
            return false;
        }
        ove oveVar = (ove) obj;
        return this.a == oveVar.a && this.b == oveVar.b && this.c.equals(oveVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return k10.k(lu2.o("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        r7f.l(parcel, 4, this.c);
        r7f.s(parcel, r);
    }
}
