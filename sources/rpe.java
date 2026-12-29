// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rpe extends c4 {
    public static final Parcelable.Creator<rpe> CREATOR = new mnh(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        long j = this.a;
        n0i.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        n0i.q(parcel, 3, 8);
        parcel.writeLong(j2);
        n0i.s(parcel, r);
    }
}
