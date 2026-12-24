// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ea extends c4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final ql6 f = new ql6("AdBreakStatus", null);
    public static final Parcelable.Creator<ea> CREATOR = new nzd((byte) 8);

    public ea(long j, long j2, String str, String str2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea)) {
            return false;
        }
        ea eaVar = (ea) obj;
        return this.a == eaVar.a && this.b == eaVar.b && af1.d(this.c, eaVar.c) && af1.d(this.d, eaVar.d) && this.e == eaVar.e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        ucf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        ucf.l(parcel, 4, this.c);
        ucf.l(parcel, 5, this.d);
        ucf.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        ucf.s(parcel, r);
    }
}
