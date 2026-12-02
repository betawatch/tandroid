// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class jje extends c4 {
    public static final Parcelable.Creator<jje> CREATOR = new a9e((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public jje(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jje) {
            return ((jje) obj).a.equals(this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder m = psb.m("Node{", this.b, ", id=", this.a, ", hops=");
        m.append(this.c);
        m.append(", isNearby=");
        m.append(this.d);
        m.append("}");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        y3f.s(parcel, r);
    }
}
