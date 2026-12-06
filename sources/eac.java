// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class eac extends c4 {
    public static final Parcelable.Creator<eac> CREATOR = new yhd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        u6f.l(parcel, 2, this.b);
        u6f.l(parcel, 3, this.c);
        u6f.s(parcel, r);
    }
}
