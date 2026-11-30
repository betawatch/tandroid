// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kec extends c4 {
    public static final Parcelable.Creator<kec> CREATOR = new zgd((byte) 20);
    public final boolean a;

    public kec(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof kec) && this.a == ((kec) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        a1f.s(parcel, r);
    }
}
