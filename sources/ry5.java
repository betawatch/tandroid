// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ry5 extends c4 {
    public static final Parcelable.Creator<ry5> CREATOR = new xpe((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public ry5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
