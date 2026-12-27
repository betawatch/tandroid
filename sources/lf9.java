// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lf9 extends c4 {
    public static final Parcelable.Creator<lf9> CREATOR;
    public final pf9 a;
    public final kmg b;
    public final ArrayList c;

    static {
        luf.y(2, kwf.a, kwf.b);
        CREATOR = new zgf((byte) 27);
    }

    public lf9(String str, byte[] bArr, ArrayList arrayList) {
        kmg kmgVar = kmg.c;
        kmg o = kmg.o(bArr.length, bArr);
        g4h.h(str);
        try {
            this.a = pf9.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (of9 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lf9)) {
            return false;
        }
        lf9 lf9Var = (lf9) obj;
        ArrayList arrayList = lf9Var.c;
        if (!this.a.equals(lf9Var.a) || !a3h.a(this.b, lf9Var.b)) {
            return false;
        }
        ArrayList arrayList2 = this.c;
        return arrayList2 == null ? arrayList == null : arrayList != null && arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String b = o0g.b(this.b.p());
        return w50.k(ayb.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        this.a.getClass();
        g6h.l(parcel, 2, "public-key");
        g6h.c(parcel, 3, this.b.p());
        g6h.p(parcel, 4, this.c);
        g6h.s(parcel, r);
    }
}
