// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class l60 extends m60 {
    public static final Parcelable.Creator<l60> CREATOR = new t0f((byte) 25);
    public final n74 a;
    public final String b;
    public final int c;

    public l60(int i, int i2, String str) {
        try {
            this.a = n74.a(i);
            this.b = str;
            this.c = i2;
        } catch (m74 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l60)) {
            return false;
        }
        l60 l60Var = (l60) obj;
        return p9f.a(this.a, l60Var.a) && p9f.a(this.b, l60Var.b) && p9f.a(Integer.valueOf(this.c), Integer.valueOf(l60Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        on9 on9Var = new on9(getClass().getSimpleName(), (byte) 29);
        String valueOf = String.valueOf((int) this.a.a);
        xvd xvdVar = new xvd((byte) 28);
        ((on9) on9Var.d).d = xvdVar;
        on9Var.d = xvdVar;
        xvdVar.c = valueOf;
        xvdVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            on9Var.O(str, "errorMessage");
        }
        return on9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        byte b = this.a.a;
        vcf.q(parcel, 2, 4);
        parcel.writeInt(b);
        vcf.l(parcel, 3, this.b);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        vcf.s(parcel, r);
    }
}
