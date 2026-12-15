// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b79 extends c4 {
    public static final Parcelable.Creator<b79> CREATOR;
    public final f79 a;
    public final gqe b;
    public final ArrayList c;

    static {
        eyd.y(2, rzd.a, rzd.b);
        CREATOR = new mkd((byte) 27);
    }

    public b79(String str, byte[] bArr, ArrayList arrayList) {
        gqe gqeVar = gqe.c;
        gqe o = gqe.o(bArr.length, bArr);
        j7f.h(str);
        try {
            this.a = f79.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (e79 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b79)) {
            return false;
        }
        b79 b79Var = (b79) obj;
        ArrayList arrayList = b79Var.c;
        if (!this.a.equals(b79Var.a) || !h6f.a(this.b, b79Var.b)) {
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
        String b = s3e.b(this.b.p());
        return o40.l(j4c.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        this.a.getClass();
        m9f.l(parcel, 2, "public-key");
        m9f.c(parcel, 3, this.b.p());
        m9f.p(parcel, 4, this.c);
        m9f.s(parcel, r);
    }
}
