// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oo7 extends c4 {
    public static final Parcelable.Creator<oo7> CREATOR = new y47((byte) 29);
    public final boolean a;
    public final int b;

    public oo7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.s(parcel, r);
    }
}
