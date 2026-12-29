// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dci extends c4 {
    public static final Parcelable.Creator<dci> CREATOR = new w5i(11);
    public final float a;
    public final int b;

    public dci(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.s(parcel, r);
    }
}
