// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class m19 extends c4 {
    public static final Parcelable.Creator<m19> CREATOR;
    public final q19 a;
    public final wje b;
    public final ArrayList c;

    static {
        srd.y(2, ftd.a, ftd.b);
        CREATOR = new bed((byte) 27);
    }

    public m19(String str, byte[] bArr, ArrayList arrayList) {
        wje wjeVar = wje.c;
        wje o = wje.o(bArr.length, bArr);
        r0f.h(str);
        try {
            this.a = q19.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (p19 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m19)) {
            return false;
        }
        m19 m19Var = (m19) obj;
        ArrayList arrayList = m19Var.c;
        if (!this.a.equals(m19Var.a) || !nze.a(this.b, m19Var.b)) {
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
        String b = hxd.b(this.b.p());
        return b00.k(irb.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        this.a.getClass();
        u2f.l(parcel, 2, "public-key");
        u2f.c(parcel, 3, this.b.p());
        u2f.p(parcel, 4, this.c);
        u2f.s(parcel, r);
    }
}
