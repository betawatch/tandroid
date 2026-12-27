// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ih0 extends c4 {
    public static final Parcelable.Creator<ih0> CREATOR = new yzf((byte) 16);
    public mh0 a;
    public String b;
    public String c;
    public nh0[] d;
    public kh0[] e;
    public String[] f;
    public fh0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.c);
        s4h.o(parcel, 5, this.d, i);
        s4h.o(parcel, 6, this.e, i);
        s4h.m(parcel, 7, this.f);
        s4h.o(parcel, 8, this.h, i);
        s4h.s(parcel, r);
    }
}
