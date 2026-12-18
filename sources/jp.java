// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jp extends c4 {
    public static final Parcelable.Creator<jp> CREATOR = g51.b;
    public static final jp d;
    public final st2 a;
    public final boolean b;
    public boolean c;

    static {
        jp jpVar = new jp(null, false);
        jpVar.c = false;
        d = jpVar;
    }

    public jp(st2 st2Var, boolean z) {
        this.a = st2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jp)) {
            return false;
        }
        jp jpVar = (jp) obj;
        return ghf.a(this.a, jpVar.a) && this.c == jpVar.c && this.b == jpVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return ny6.o("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        hkf.s(parcel, r);
    }
}
