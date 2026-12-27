// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gth extends c4 {
    public static final Parcelable.Creator<gth> CREATOR = new qrh((byte) 14);
    public final ptg a;
    public final long b;
    public final int c;
    public final String d;
    public final rhg e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public gth(ptg ptgVar, long j, int i, String str, rhg rhgVar, boolean z, int i2, int i3, String str2) {
        this.a = ptgVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = rhgVar;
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
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        g6h.l(parcel, 4, this.d);
        g6h.k(parcel, 5, this.e, i);
        g6h.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        g6h.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        g6h.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        g6h.l(parcel, 9, this.r);
        g6h.s(parcel, r);
    }
}
