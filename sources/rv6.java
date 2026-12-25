// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rv6 extends c4 {
    public static final Parcelable.Creator<rv6> CREATOR = new w8f((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        nlf.l(parcel, 3, this.b);
        double d = this.c;
        nlf.q(parcel, 4, 8);
        parcel.writeDouble(d);
        nlf.l(parcel, 5, this.d);
        long j = this.e;
        nlf.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        nlf.q(parcel, 7, 4);
        parcel.writeInt(i3);
        nlf.s(parcel, r);
    }
}
