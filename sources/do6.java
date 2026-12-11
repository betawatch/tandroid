// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class do6 extends c4 {
    public static final Parcelable.Creator<do6> CREATOR = new eve((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = this.a;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        i7f.l(parcel, 3, this.b);
        double d = this.c;
        i7f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        i7f.l(parcel, 5, this.d);
        long j = this.e;
        i7f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        i7f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        i7f.s(parcel, r);
    }
}
