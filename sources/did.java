// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class did extends c4 {
    public static final Parcelable.Creator<did> CREATOR = new lhd(6);
    public final ohd a;
    public final ohd b;

    public did(ohd ohdVar, ohd ohdVar2) {
        this.a = ohdVar;
        this.b = ohdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof did)) {
            return false;
        }
        did didVar = (did) obj;
        return re1.d(this.a, didVar.a) && re1.d(this.b, didVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.k(parcel, 3, this.b, i);
        m1f.s(parcel, r);
    }
}
