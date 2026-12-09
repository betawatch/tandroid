// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class h69 extends c4 {
    public static final Parcelable.Creator<h69> CREATOR;
    public final l69 a;
    public final loe b;
    public final ArrayList c;

    static {
        jwd.y(2, wxd.a, wxd.b);
        CREATOR = new rid((byte) 27);
    }

    public h69(String str, byte[] bArr, ArrayList arrayList) {
        loe loeVar = loe.c;
        loe o = loe.o(bArr.length, bArr);
        o5f.h(str);
        try {
            this.a = l69.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (k69 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h69)) {
            return false;
        }
        h69 h69Var = (h69) obj;
        ArrayList arrayList = h69Var.c;
        if (!this.a.equals(h69Var.a) || !m4f.a(this.b, h69Var.b)) {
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
        String b = x1e.b(this.b.p());
        return k10.k(kwb.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        this.a.getClass();
        r7f.l(parcel, 2, "public-key");
        r7f.c(parcel, 3, this.b.p());
        r7f.p(parcel, 4, this.c);
        r7f.s(parcel, r);
    }
}
