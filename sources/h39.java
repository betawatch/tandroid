// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class h39 extends c4 {
    public static final Parcelable.Creator<h39> CREATOR;
    public final l39 a;
    public final yle b;
    public final ArrayList c;

    static {
        wtd.y(2, jvd.a, jvd.b);
        CREATOR = new egd((byte) 27);
    }

    public h39(String str, byte[] bArr, ArrayList arrayList) {
        yle yleVar = yle.c;
        yle o = yle.o(bArr.length, bArr);
        v2f.h(str);
        try {
            this.a = l39.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (k39 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h39)) {
            return false;
        }
        h39 h39Var = (h39) obj;
        ArrayList arrayList = h39Var.c;
        if (!this.a.equals(h39Var.a) || !q1f.a(this.b, h39Var.b)) {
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
        String b = lzd.b(this.b.p());
        return z00.k(utb.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        this.a.getClass();
        w4f.l(parcel, 2, "public-key");
        w4f.c(parcel, 3, this.b.p());
        w4f.p(parcel, 4, this.c);
        w4f.s(parcel, r);
    }
}
