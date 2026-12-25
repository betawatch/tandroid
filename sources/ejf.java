// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ejf extends c4 {
    public static final Parcelable.Creator<ejf> CREATOR = new w8f((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        nlf.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        nlf.s(parcel, r);
    }
}
