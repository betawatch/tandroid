// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class flf extends e4 {
    public static final Parcelable.Creator<flf> CREATOR = new ty6((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public flf(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof flf)) {
            return false;
        }
        flf flfVar = (flf) obj;
        return this.a == flfVar.a && mt5.a(this.b, flfVar.b) && this.c == flfVar.c;
    }

    public final int hashCode() {
        return sr2.k(this.a * 31, 31, this.b) + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.l(parcel, 2, this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9i.s(parcel, r);
    }
}
