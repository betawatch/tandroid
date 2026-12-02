// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class q29 extends c4 {
    public static final Parcelable.Creator<q29> CREATOR;
    public final u29 a;
    public final zke b;
    public final ArrayList c;

    static {
        xsd.y(2, kud.a, kud.b);
        CREATOR = new ffd((byte) 27);
    }

    public q29(String str, byte[] bArr, ArrayList arrayList) {
        zke zkeVar = zke.c;
        zke o = zke.o(bArr.length, bArr);
        x1f.h(str);
        try {
            this.a = u29.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (t29 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q29)) {
            return false;
        }
        q29 q29Var = (q29) obj;
        ArrayList arrayList = q29Var.c;
        if (!this.a.equals(q29Var.a) || !s0f.a(this.b, q29Var.b)) {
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
        String b = lyd.b(this.b.p());
        return m00.k(psb.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        this.a.getClass();
        y3f.l(parcel, 2, "public-key");
        y3f.c(parcel, 3, this.b.p());
        y3f.p(parcel, 4, this.c);
        y3f.s(parcel, r);
    }
}
