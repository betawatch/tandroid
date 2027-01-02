// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lui extends e4 {
    public static final Parcelable.Creator<lui> CREATOR = new vsi((byte) 14);
    public final xuh a;
    public final long b;
    public final int c;
    public final String d;
    public final ajh e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public lui(xuh xuhVar, long j, int i, String str, ajh ajhVar, boolean z, int i2, int i3, String str2) {
        this.a = xuhVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = ajhVar;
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
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9i.l(parcel, 4, this.d);
        c9i.k(parcel, 5, this.e, i);
        c9i.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        c9i.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        c9i.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        c9i.l(parcel, 9, this.r);
        c9i.s(parcel, r);
    }
}
