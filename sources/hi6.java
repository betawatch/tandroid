// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hi6 extends c4 {
    public static final Parcelable.Creator<hi6> CREATOR = new yhd((byte) 8);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public hi6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u6f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        u6f.s(parcel, r);
    }
}
