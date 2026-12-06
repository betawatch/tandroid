// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gjf extends c4 {
    public static final Parcelable.Creator<gjf> CREATOR = new fdf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public gjf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        u6f.l(parcel, 3, this.c);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u6f.s(parcel, r);
    }
}
