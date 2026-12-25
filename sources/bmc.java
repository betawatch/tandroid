// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bmc extends c4 {
    public static final Parcelable.Creator<bmc> CREATOR = new jwd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        nlf.l(parcel, 2, this.b);
        nlf.l(parcel, 3, this.c);
        nlf.s(parcel, r);
    }
}
