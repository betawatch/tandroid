// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ea extends e4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final ii6 f = new ii6("AdBreakStatus", null);
    public static final Parcelable.Creator<ea> CREATOR = new xtg((byte) 8);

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
        return this.a == eaVar.a && this.b == eaVar.b && se1.d(this.c, eaVar.c) && se1.d(this.d, eaVar.d) && this.e == eaVar.e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        o8i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        o8i.l(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        o8i.s(parcel, r);
    }
}
