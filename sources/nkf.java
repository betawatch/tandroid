// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nkf extends c4 {
    public static final Parcelable.Creator<nkf> CREATOR = new vjf(6);
    public final yjf a;
    public final yjf b;

    public nkf(yjf yjfVar, yjf yjfVar2) {
        this.a = yjfVar;
        this.b = yjfVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nkf)) {
            return false;
        }
        nkf nkfVar = (nkf) obj;
        return og1.d(this.a, nkfVar.a) && og1.d(this.b, nkfVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        s4h.k(parcel, 3, this.b, i);
        s4h.s(parcel, r);
    }
}
