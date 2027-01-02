// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ea extends e4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final dg6 f = new dg6("AdBreakStatus", null);
    public static final Parcelable.Creator<ea> CREATOR = new qtg((byte) 8);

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
        return this.a == eaVar.a && this.b == eaVar.b && me1.d(this.c, eaVar.c) && me1.d(this.d, eaVar.d) && this.e == eaVar.e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        c9i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        c9i.l(parcel, 4, this.c);
        c9i.l(parcel, 5, this.d);
        c9i.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        c9i.s(parcel, r);
    }
}
