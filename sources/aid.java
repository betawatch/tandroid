// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aid extends c4 {
    public static final Parcelable.Creator<aid> CREATOR = new pmd(15);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public boolean s;
    public String w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.l(parcel, 5, this.d);
        u6f.l(parcel, 6, this.e);
        u6f.l(parcel, 7, this.f);
        u6f.l(parcel, 8, this.h);
        u6f.l(parcel, 9, this.n);
        u6f.l(parcel, 10, this.r);
        boolean z = this.s;
        u6f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        u6f.l(parcel, 12, this.w);
        u6f.s(parcel, r);
    }
}
