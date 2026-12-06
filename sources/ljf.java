// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ljf extends c4 {
    public static final Parcelable.Creator<ljf> CREATOR = new fdf(11);
    public final float a;
    public final int b;

    public ljf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u6f.s(parcel, r);
    }
}
