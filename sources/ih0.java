// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ih0 extends c4 {
    public static final Parcelable.Creator<ih0> CREATOR = new jwd(0);
    public int a;
    public String[] b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        nlf.m(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
