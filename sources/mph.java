// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mph extends c4 {
    public static final Parcelable.Creator<mph> CREATOR = new bqh((byte) 5);
    public final boolean a;

    public mph(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mph) && this.a == ((mph) obj).a;
    }

    public final int hashCode() {
        return this.a ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        s4h.s(parcel, r);
    }
}
