// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class r7g extends c4 {
    public static final Parcelable.Creator<r7g> CREATOR = new f7g((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public r7g(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.l(parcel, 2, this.b);
        n0i.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        n0i.s(parcel, r);
    }
}
