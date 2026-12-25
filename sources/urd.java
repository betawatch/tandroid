// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class urd extends c4 {
    public static final Parcelable.Creator<urd> CREATOR = new ha7((byte) 25);
    public final String a;

    public urd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
