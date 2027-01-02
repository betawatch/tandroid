// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mz8 extends e4 {
    public static final Parcelable.Creator<mz8> CREATOR;
    public final qz8 a;
    public final tnh b;
    public final ArrayList c;

    static {
        uvg.y(2, xxg.a, xxg.b);
        CREATOR = new jig((byte) 27);
    }

    public mz8(String str, byte[] bArr, ArrayList arrayList) {
        tnh tnhVar = tnh.c;
        tnh o = tnh.o(bArr.length, bArr);
        c7i.h(str);
        try {
            this.a = qz8.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (pz8 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mz8)) {
            return false;
        }
        mz8 mz8Var = (mz8) obj;
        ArrayList arrayList = mz8Var.c;
        if (!this.a.equals(mz8Var.a) || !y5i.a(this.b, mz8Var.b)) {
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
        String b = n2h.b(this.b.p());
        return b50.k(dja.n("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        this.a.getClass();
        c9i.l(parcel, 2, "public-key");
        c9i.c(parcel, 3, this.b.p());
        c9i.p(parcel, 4, this.c);
        c9i.s(parcel, r);
    }
}
