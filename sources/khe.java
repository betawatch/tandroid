// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class khe extends c4 {
    public static final Parcelable.Creator<khe> CREATOR = new aa7((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public khe(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof khe)) {
            return false;
        }
        khe kheVar = (khe) obj;
        return this.a == kheVar.a && g46.a(this.b, kheVar.b) && this.c == kheVar.c;
    }

    public final int hashCode() {
        return rw2.k(this.a * 31, 31, this.b) + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.l(parcel, 2, this.b);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4h.s(parcel, r);
    }
}
