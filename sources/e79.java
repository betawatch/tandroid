// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e79 extends c4 {
    public static final Parcelable.Creator<e79> CREATOR;
    public final i79 a;
    public final kqe b;
    public final ArrayList c;

    static {
        iyd.y(2, vzd.a, vzd.b);
        CREATOR = new qkd((byte) 27);
    }

    public e79(String str, byte[] bArr, ArrayList arrayList) {
        kqe kqeVar = kqe.c;
        kqe o = kqe.o(bArr.length, bArr);
        n7f.h(str);
        try {
            this.a = i79.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (h79 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e79)) {
            return false;
        }
        e79 e79Var = (e79) obj;
        ArrayList arrayList = e79Var.c;
        if (!this.a.equals(e79Var.a) || !l6f.a(this.b, e79Var.b)) {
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
        String b = w3e.b(this.b.p());
        return o40.l(n4c.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        this.a.getClass();
        q9f.l(parcel, 2, "public-key");
        q9f.c(parcel, 3, this.b.p());
        q9f.p(parcel, 4, this.c);
        q9f.s(parcel, r);
    }
}
