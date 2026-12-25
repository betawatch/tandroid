// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class i6g extends c4 {
    public static final Parcelable.Creator<i6g> CREATOR = new grf(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public i6g(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        nlf.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        nlf.s(parcel, r);
    }
}
