// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class rhf extends c4 {
    public static final Parcelable.Creator<rhf> CREATOR = new lbf(11);
    public final float a;
    public final int b;

    public rhf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        w4f.s(parcel, r);
    }
}
