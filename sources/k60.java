// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k60 extends l60 {
    public static final Parcelable.Creator<k60> CREATOR = new mve((byte) 25);
    public final a74 a;
    public final String b;
    public final int c;

    public k60(int i, int i2, String str) {
        try {
            this.a = a74.a(i);
            this.b = str;
            this.c = i2;
        } catch (z64 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k60)) {
            return false;
        }
        k60 k60Var = (k60) obj;
        return m4f.a(this.a, k60Var.a) && m4f.a(this.b, k60Var.b) && m4f.a(Integer.valueOf(this.c), Integer.valueOf(k60Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        kv9 kv9Var = new kv9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        pqd pqdVar = new pqd((byte) 25, false);
        ((kv9) kv9Var.d).d = pqdVar;
        kv9Var.d = pqdVar;
        pqdVar.c = valueOf;
        pqdVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            kv9Var.B(str, "errorMessage");
        }
        return kv9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        byte b = this.a.a;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(b);
        r7f.l(parcel, 3, this.b);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        r7f.s(parcel, r);
    }
}
