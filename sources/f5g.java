// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f5g extends c4 {
    public static final Parcelable.Creator<f5g> CREATOR = new cqf(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public f5g(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        hkf.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        hkf.s(parcel, r);
    }
}
