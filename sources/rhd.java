// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rhd extends c4 {
    public static final Parcelable.Creator<rhd> CREATOR = new zgd(6);
    public final chd a;
    public final chd b;

    public rhd(chd chdVar, chd chdVar2) {
        this.a = chdVar;
        this.b = chdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rhd)) {
            return false;
        }
        rhd rhdVar = (rhd) obj;
        return sd1.d(this.a, rhdVar.a) && sd1.d(this.b, rhdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.k(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
