// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class af0 extends c4 {
    public static final Parcelable.Creator<af0> CREATOR = new a0e((byte) 16);
    public ef0 a;
    public String b;
    public String c;
    public ff0[] d;
    public cf0[] e;
    public String[] f;
    public xe0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.o(parcel, 5, this.d, i);
        y3f.o(parcel, 6, this.e, i);
        y3f.m(parcel, 7, this.f);
        y3f.o(parcel, 8, this.h, i);
        y3f.s(parcel, r);
    }
}
