// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class in2 extends c4 {
    public static final Parcelable.Creator<in2> CREATOR = new e61((byte) 8);
    public final boolean a;

    public in2(boolean z) {
        this.a = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        nlf.s(parcel, r);
    }
}
