// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lrc extends c4 {
    public static final Parcelable.Creator<lrc> CREATOR = new w47((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public lrc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lrc)) {
            return false;
        }
        lrc lrcVar = (lrc) obj;
        return this.a == lrcVar.a && ry5.a(this.b, lrcVar.b) && this.c == lrcVar.c;
    }

    public final int hashCode() {
        return xu2.h(this.a * 31, 31, this.b) + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.l(parcel, 2, this.b);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        ucf.s(parcel, r);
    }
}
