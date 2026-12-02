// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cjc extends c4 {
    public static final Parcelable.Creator<cjc> CREATOR = new p07((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public cjc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cjc)) {
            return false;
        }
        cjc cjcVar = (cjc) obj;
        return this.a == cjcVar.a && uu5.a(this.b, cjcVar.b) && this.c == cjcVar.c;
    }

    public final int hashCode() {
        return et2.j(this.a * 31, 31, this.b) + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.l(parcel, 2, this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        y3f.s(parcel, r);
    }
}
