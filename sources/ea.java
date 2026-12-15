// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ea extends c4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final bl6 f = new bl6("AdBreakStatus", null);
    public static final Parcelable.Creator<ea> CREATOR = new zvd((byte) 8);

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
        return this.a == eaVar.a && this.b == eaVar.b && ef1.d(this.c, eaVar.c) && ef1.d(this.d, eaVar.d) && this.e == eaVar.e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        m9f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        m9f.l(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        m9f.s(parcel, r);
    }
}
