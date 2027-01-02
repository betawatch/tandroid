// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fk6 extends e4 {
    public static final Parcelable.Creator<fk6> CREATOR = new tuh((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        int i2 = this.a;
        c9i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        c9i.l(parcel, 3, this.b);
        double d = this.c;
        c9i.q(parcel, 4, 8);
        parcel.writeDouble(d);
        c9i.l(parcel, 5, this.d);
        long j = this.e;
        c9i.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        c9i.q(parcel, 7, 4);
        parcel.writeInt(i3);
        c9i.s(parcel, r);
    }
}
