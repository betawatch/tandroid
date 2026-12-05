// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bsf extends c4 {
    public static final Parcelable.Creator<bsf> CREATOR = new zcf(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public bsf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q6f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        q6f.s(parcel, r);
    }
}
