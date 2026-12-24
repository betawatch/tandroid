// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kqc extends c4 {
    public static final Parcelable.Creator<kqc> CREATOR = new psd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public kqc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kqc)) {
            return false;
        }
        kqc kqcVar = (kqc) obj;
        return this.a == kqcVar.a && this.b == kqcVar.b && this.c == kqcVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        ucf.s(parcel, r);
    }
}
