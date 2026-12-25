// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cef extends c4 {
    public static final Parcelable.Creator<cef> CREATOR = new w8f((byte) 17);
    public Bundle a;
    public ng4[] b;
    public int c;
    public vx2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.b(parcel, 1, this.a);
        nlf.o(parcel, 2, this.b, i);
        int i2 = this.c;
        nlf.q(parcel, 3, 4);
        parcel.writeInt(i2);
        nlf.k(parcel, 4, this.d, i);
        nlf.s(parcel, r);
    }
}
