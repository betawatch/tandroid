// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class b2f extends c4 {
    public static final Parcelable.Creator<b2f> CREATOR = new xpe((byte) 17);
    public final int a;
    public final rge b;

    public b2f(int i, rge rgeVar) {
        this.a = i;
        this.b = rgeVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 3, this.b, i);
        nlf.s(parcel, r);
    }
}
