// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class le9 extends c4 {
    public static final Parcelable.Creator<le9> CREATOR;
    public final pe9 a;
    public final vkg b;
    public final ArrayList c;

    static {
        wsf.y(2, avf.a, avf.b);
        CREATOR = new kff((byte) 27);
    }

    public le9(String str, byte[] bArr, ArrayList arrayList) {
        vkg vkgVar = vkg.c;
        vkg o = vkg.o(bArr.length, bArr);
        t2h.h(str);
        try {
            this.a = pe9.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (oe9 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof le9)) {
            return false;
        }
        le9 le9Var = (le9) obj;
        ArrayList arrayList = le9Var.c;
        if (!this.a.equals(le9Var.a) || !m1h.a(this.b, le9Var.b)) {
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
        String b = dzf.b(this.b.p());
        return w50.k(uwb.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        this.a.getClass();
        s4h.l(parcel, 2, "public-key");
        s4h.c(parcel, 3, this.b.p());
        s4h.p(parcel, 4, this.c);
        s4h.s(parcel, r);
    }
}
