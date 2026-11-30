// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aa extends c4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final mf6 f = new mf6("AdBreakStatus", null);
    public static final Parcelable.Creator<aa> CREATOR = new wnd((byte) 8);

    public aa(long j, long j2, String str, String str2, long j3) {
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
        if (!(obj instanceof aa)) {
            return false;
        }
        aa aaVar = (aa) obj;
        return this.a == aaVar.a && this.b == aaVar.b && sd1.d(this.c, aaVar.c) && sd1.d(this.d, aaVar.d) && this.e == aaVar.e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        a1f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        a1f.l(parcel, 4, this.c);
        a1f.l(parcel, 5, this.d);
        a1f.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        a1f.s(parcel, r);
    }
}
