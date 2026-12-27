// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e2h extends c4 {
    public static final Parcelable.Creator<e2h> CREATOR = new wrg((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        int i2 = this.a;
        s4h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        s4h.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        s4h.s(parcel, r);
    }
}
