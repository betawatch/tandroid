// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cmf extends c4 {
    public static final Parcelable.Creator<cmf> CREATOR = new klf(6);
    public final nlf a;
    public final nlf b;

    public cmf(nlf nlfVar, nlf nlfVar2) {
        this.a = nlfVar;
        this.b = nlfVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cmf)) {
            return false;
        }
        cmf cmfVar = (cmf) obj;
        return pg1.d(this.a, cmfVar.a) && pg1.d(this.b, cmfVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.k(parcel, 3, this.b, i);
        g6h.s(parcel, r);
    }
}
