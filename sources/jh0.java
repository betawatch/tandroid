// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jh0 extends c4 {
    public static final Parcelable.Creator<jh0> CREATOR = new y8g((byte) 24);
    public String H;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public String s;
    public String w;
    public String x;
    public String y;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.c);
        s4h.l(parcel, 5, this.d);
        s4h.l(parcel, 6, this.e);
        s4h.l(parcel, 7, this.f);
        s4h.l(parcel, 8, this.h);
        s4h.l(parcel, 9, this.n);
        s4h.l(parcel, 10, this.r);
        s4h.l(parcel, 11, this.s);
        s4h.l(parcel, 12, this.w);
        s4h.l(parcel, 13, this.x);
        s4h.l(parcel, 14, this.y);
        s4h.l(parcel, 15, this.H);
        s4h.s(parcel, r);
    }
}
