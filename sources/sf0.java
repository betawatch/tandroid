// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sf0 extends c4 {
    public static final Parcelable.Creator<sf0> CREATOR = new tbe((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public rf0 f;
    public rf0 h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.l(parcel, 5, this.d);
        u6f.l(parcel, 6, this.e);
        u6f.k(parcel, 7, this.f, i);
        u6f.k(parcel, 8, this.h, i);
        u6f.s(parcel, r);
    }
}
