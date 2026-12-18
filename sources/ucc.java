// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ucc extends c4 {
    public static final Parcelable.Creator<ucc> CREATOR = new pzd(9);
    public final scc a;
    public final String b;

    static {
        new ucc("supported", null);
        new ucc("not-supported", null);
    }

    public ucc(String str, String str2) {
        mif.h(str);
        try {
            this.a = scc.a(str);
            this.b = str2;
        } catch (tcc e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ucc)) {
            return false;
        }
        ucc uccVar = (ucc) obj;
        return frf.a(this.a, uccVar.a) && frf.a(this.b, uccVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a.a);
        hkf.l(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
