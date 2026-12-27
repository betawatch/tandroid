// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u70 extends v70 {
    public static final Parcelable.Creator<u70> CREATOR = new wrg((byte) 25);
    public final lb4 a;
    public final String b;
    public final int c;

    public u70(int i, int i2, String str) {
        try {
            this.a = lb4.a(i);
            this.b = str;
            this.c = i2;
        } catch (kb4 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u70)) {
            return false;
        }
        u70 u70Var = (u70) obj;
        return m1h.a(this.a, u70Var.a) && m1h.a(this.b, u70Var.b) && m1h.a(Integer.valueOf(this.c), Integer.valueOf(u70Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        ymf ymfVar = new ymf(getClass().getSimpleName(), (byte) 2);
        String valueOf = String.valueOf((int) this.a.a);
        bnf bnfVar = new bnf((byte) 1);
        ((ymf) ymfVar.d).d = bnfVar;
        ymfVar.d = bnfVar;
        bnfVar.c = valueOf;
        bnfVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            ymfVar.b(str, "errorMessage");
        }
        return ymfVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        byte b = this.a.a;
        s4h.q(parcel, 2, 4);
        parcel.writeInt(b);
        s4h.l(parcel, 3, this.b);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        s4h.s(parcel, r);
    }
}
