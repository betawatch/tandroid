// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rrh extends c4 {
    public static final Parcelable.Creator<rrh> CREATOR = new bqh((byte) 14);
    public final asg a;
    public final long b;
    public final int c;
    public final String d;
    public final cgg e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public rrh(asg asgVar, long j, int i, String str, cgg cggVar, boolean z, int i2, int i3, String str2) {
        this.a = asgVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = cggVar;
        this.f = z;
        this.h = i2;
        this.n = i3;
        this.r = str2;
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "UsageInfo[documentId=" + this.a + ", timestamp=" + this.b + ", usageType=" + this.c + ", status=" + this.n + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 1, this.a, i);
        s4h.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4h.l(parcel, 4, this.d);
        s4h.k(parcel, 5, this.e, i);
        s4h.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        s4h.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        s4h.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        s4h.l(parcel, 9, this.r);
        s4h.s(parcel, r);
    }
}
