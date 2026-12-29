// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class muf extends c4 {
    public static final Parcelable.Creator<muf> CREATOR = new w5i((byte) 9);
    public String a;
    public String b;
    public rpe c;
    public n9f d;
    public n9f e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.k(parcel, 4, this.c, i);
        n0i.k(parcel, 5, this.d, i);
        n0i.k(parcel, 6, this.e, i);
        n0i.s(parcel, r);
    }
}
