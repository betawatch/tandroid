// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j6e extends c4 {
    public static final Parcelable.Creator<j6e> CREATOR = new d6e((byte) 12);
    public final die a;
    public final die b;

    public j6e(die dieVar, die dieVar2) {
        this.a = dieVar;
        this.b = dieVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j6e)) {
            return false;
        }
        j6e j6eVar = (j6e) obj;
        return txe.a(this.a, j6eVar.a) && txe.a(this.b, j6eVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        die dieVar = this.a;
        a1f.c(parcel, 1, dieVar == null ? null : dieVar.p());
        die dieVar2 = this.b;
        a1f.c(parcel, 2, dieVar2 != null ? dieVar2.p() : null);
        a1f.s(parcel, r);
    }
}
