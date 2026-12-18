// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h0e extends c4 {
    public static final Parcelable.Creator<h0e> CREATOR = new pzd(6);
    public final szd a;
    public final szd b;

    public h0e(szd szdVar, szd szdVar2) {
        this.a = szdVar;
        this.b = szdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0e)) {
            return false;
        }
        h0e h0eVar = (h0e) obj;
        return vf1.d(this.a, h0eVar.a) && vf1.d(this.b, h0eVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.k(parcel, 3, this.b, i);
        hkf.s(parcel, r);
    }
}
