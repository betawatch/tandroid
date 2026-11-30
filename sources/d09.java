// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class d09 extends c4 {
    public static final Parcelable.Creator<d09> CREATOR;
    public final h09 a;
    public final die b;
    public final ArrayList c;

    static {
        aqd.y(2, lmd.a, lmd.b);
        CREATOR = new jcd((byte) 27);
    }

    public d09(String str, byte[] bArr, ArrayList arrayList) {
        die dieVar = die.c;
        die o = die.o(bArr.length, bArr);
        vye.h(str);
        try {
            this.a = h09.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (g09 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d09)) {
            return false;
        }
        d09 d09Var = (d09) obj;
        ArrayList arrayList = d09Var.c;
        if (!this.a.equals(d09Var.a) || !txe.a(this.b, d09Var.b)) {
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
        String b = ivd.b(this.b.p());
        return b00.k(mqb.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        this.a.getClass();
        a1f.l(parcel, 2, "public-key");
        a1f.c(parcel, 3, this.b.p());
        a1f.p(parcel, 4, this.c);
        a1f.s(parcel, r);
    }
}
