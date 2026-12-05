// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mid extends c4 {
    public static final Parcelable.Creator<mid> CREATOR = new shd((byte) 11);
    public final long a;

    public mid(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof mid) && this.a == ((mid) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        q6f.s(parcel, r);
    }
}
