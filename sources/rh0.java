// default package

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rh0 extends c4 {
    public static final Parcelable.Creator<rh0> CREATOR = new vjf((byte) 14);
    public jh0 H;
    public byte[] I;
    public boolean J;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public kh0 f;
    public nh0 h;
    public oh0 n;
    public qh0 r;
    public ph0 s;
    public lh0 w;
    public hh0 x;
    public ih0 y;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        int i2 = this.a;
        s4h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.c);
        int i3 = this.d;
        s4h.q(parcel, 5, 4);
        parcel.writeInt(i3);
        s4h.o(parcel, 6, this.e, i);
        s4h.k(parcel, 7, this.f, i);
        s4h.k(parcel, 8, this.h, i);
        s4h.k(parcel, 9, this.n, i);
        s4h.k(parcel, 10, this.r, i);
        s4h.k(parcel, 11, this.s, i);
        s4h.k(parcel, 12, this.w, i);
        s4h.k(parcel, 13, this.x, i);
        s4h.k(parcel, 14, this.y, i);
        s4h.k(parcel, 15, this.H, i);
        s4h.c(parcel, 16, this.I);
        boolean z = this.J;
        s4h.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        s4h.s(parcel, r);
    }
}
