// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dmh extends e4 {
    public static final Parcelable.Creator<dmh> CREATOR = new vbh((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public dmh(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dmh) {
            return ((dmh) obj).a.equals(this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder n = dja.n("Node{", this.b, ", id=", this.a, ", hops=");
        n.append(this.c);
        n.append(", isNearby=");
        n.append(this.d);
        n.append("}");
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9i.s(parcel, r);
    }
}
