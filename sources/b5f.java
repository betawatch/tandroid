// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b5f extends c4 {
    public static final Parcelable.Creator<b5f> CREATOR = new tue((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        u6f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        u6f.s(parcel, r);
    }
}
