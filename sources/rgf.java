// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class rgf extends c4 {
    public static final Parcelable.Creator<rgf> CREATOR = new laf(11);
    public final float a;
    public final int b;

    public rgf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.s(parcel, r);
    }
}
