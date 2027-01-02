// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ah7 extends e4 {
    public static final Parcelable.Creator<ah7> CREATOR = new reg(13);
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String h;
    public final int n;
    public final int r;

    public ah7(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.h = str2;
        this.n = i4;
        this.r = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9i.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        c9i.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        c9i.l(parcel, 6, this.f);
        c9i.l(parcel, 7, this.h);
        c9i.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        c9i.q(parcel, 9, 4);
        parcel.writeInt(this.r);
        c9i.s(parcel, r);
    }
}
