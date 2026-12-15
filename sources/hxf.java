// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hxf extends c4 {
    public static final Parcelable.Creator<hxf> CREATOR = new rvf((byte) 14);
    public final pxe a;
    public final long b;
    public final int c;
    public final String d;
    public final qle e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public hxf(pxe pxeVar, long j, int i, String str, qle qleVar, boolean z, int i2, int i3, String str2) {
        this.a = pxeVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = qleVar;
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
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q9f.l(parcel, 4, this.d);
        q9f.k(parcel, 5, this.e, i);
        q9f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        q9f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        q9f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        q9f.l(parcel, 9, this.r);
        q9f.s(parcel, r);
    }
}
