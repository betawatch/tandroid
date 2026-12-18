// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class aze extends c4 {
    public static final Parcelable.Creator<aze> CREATOR = new roe((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public aze(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aze) {
            return ((aze) obj).a.equals(this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder j = cyb.j("Node{", this.b, ", id=", this.a, ", hops=");
        j.append(this.c);
        j.append(", isNearby=");
        j.append(this.d);
        j.append("}");
        return j.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        hkf.s(parcel, r);
    }
}
