// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o2h extends c4 {
    public static final Parcelable.Creator<o2h> CREATOR = new pvg((byte) 27);
    public final int a;
    public final weh b;

    public o2h(int i, weh wehVar) {
        this.a = i;
        this.b = wehVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 3, this.b, i);
        n0i.s(parcel, r);
    }
}
