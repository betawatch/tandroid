// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cmf extends c4 {
    public static final Parcelable.Creator<cmf> CREATOR = new wff(11);
    public final float a;
    public final int b;

    public cmf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.s(parcel, r);
    }
}
