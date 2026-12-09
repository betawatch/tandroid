// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ljd extends c4 {
    public static final Parcelable.Creator<ljd> CREATOR = new rid((byte) 11);
    public final long a;

    public ljd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ljd) && this.a == ((ljd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        r7f.s(parcel, r);
    }
}
