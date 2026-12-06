// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k1d extends c4 {
    public static final Parcelable.Creator<k1d> CREATOR = new fdf((byte) 9);
    public String a;
    public String b;
    public jzb c;
    public nic d;
    public nic e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.k(parcel, 4, this.c, i);
        u6f.k(parcel, 5, this.d, i);
        u6f.k(parcel, 6, this.e, i);
        u6f.s(parcel, r);
    }
}
