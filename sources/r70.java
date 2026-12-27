// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r70 extends c4 {
    public static final Parcelable.Creator<r70> CREATOR = new yzf((byte) 13);
    public final boolean a;

    public r70(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof r70) && this.a == ((r70) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        s4h.s(parcel, r);
    }
}
