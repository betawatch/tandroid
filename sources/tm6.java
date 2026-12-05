// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tm6 extends c4 {
    public static final Parcelable.Creator<tm6> CREATOR = new oue((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q6f.l(parcel, 3, this.b);
        double d = this.c;
        q6f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        q6f.l(parcel, 5, this.d);
        long j = this.e;
        q6f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        q6f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        q6f.s(parcel, r);
    }
}
