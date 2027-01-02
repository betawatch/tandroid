// default package

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rg0 extends e4 {
    public static final Parcelable.Creator<rg0> CREATOR = new wmg((byte) 14);
    public jg0 H;
    public byte[] I;
    public boolean J;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public kg0 f;
    public ng0 h;
    public og0 n;
    public qg0 r;
    public pg0 s;
    public lg0 w;
    public hg0 x;
    public ig0 y;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        int i2 = this.a;
        c9i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        c9i.l(parcel, 3, this.b);
        c9i.l(parcel, 4, this.c);
        int i3 = this.d;
        c9i.q(parcel, 5, 4);
        parcel.writeInt(i3);
        c9i.o(parcel, 6, this.e, i);
        c9i.k(parcel, 7, this.f, i);
        c9i.k(parcel, 8, this.h, i);
        c9i.k(parcel, 9, this.n, i);
        c9i.k(parcel, 10, this.r, i);
        c9i.k(parcel, 11, this.s, i);
        c9i.k(parcel, 12, this.w, i);
        c9i.k(parcel, 13, this.x, i);
        c9i.k(parcel, 14, this.y, i);
        c9i.k(parcel, 15, this.H, i);
        c9i.c(parcel, 16, this.I);
        boolean z = this.J;
        c9i.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        c9i.s(parcel, r);
    }
}
