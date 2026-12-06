// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class slc extends c4 {
    public static final Parcelable.Creator<slc> CREATOR = new a27((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public slc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof slc)) {
            return false;
        }
        slc slcVar = (slc) obj;
        return this.a == slcVar.a && dw5.a(this.b, slcVar.b) && this.c == slcVar.c;
    }

    public final int hashCode() {
        return gu2.i(this.a * 31, 31, this.b) + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.l(parcel, 2, this.b);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u6f.s(parcel, r);
    }
}
