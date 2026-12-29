// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uxh extends c4 {
    public static final Parcelable.Creator<uxh> CREATOR = new mnh((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        n0i.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        n0i.s(parcel, r);
    }
}
