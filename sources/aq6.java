// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aq6 extends c4 {
    public static final Parcelable.Creator<aq6> CREATOR = new mnh((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        n0i.l(parcel, 3, this.b);
        double d = this.c;
        n0i.q(parcel, 4, 8);
        parcel.writeDouble(d);
        n0i.l(parcel, 5, this.d);
        long j = this.e;
        n0i.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        n0i.q(parcel, 7, 4);
        parcel.writeInt(i3);
        n0i.s(parcel, r);
    }
}
