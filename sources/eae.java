// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class eae extends c4 {
    public static final Parcelable.Creator<eae> CREATOR = new y9e((byte) 12);
    public final xle a;
    public final xle b;

    public eae(xle xleVar, xle xleVar2) {
        this.a = xleVar;
        this.b = xleVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eae)) {
            return false;
        }
        eae eaeVar = (eae) obj;
        return p1f.a(this.a, eaeVar.a) && p1f.a(this.b, eaeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        xle xleVar = this.a;
        v4f.c(parcel, 1, xleVar == null ? null : xleVar.p());
        xle xleVar2 = this.b;
        v4f.c(parcel, 2, xleVar2 != null ? xleVar2.p() : null);
        v4f.s(parcel, r);
    }
}
