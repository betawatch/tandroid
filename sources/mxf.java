// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mxf extends c4 {
    public static final Parcelable.Creator<mxf> CREATOR = new grf(11);
    public final float a;
    public final int b;

    public mxf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.s(parcel, r);
    }
}
