// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class uhc extends c4 {
    public static final Parcelable.Creator<uhc> CREATOR = new ukd((byte) 20);
    public final boolean a;

    public uhc(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof uhc) && this.a == ((uhc) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.s(parcel, r);
    }
}
