// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class a60 extends b60 {
    public static final Parcelable.Creator<a60> CREATOR = new oue((byte) 25);
    public final s64 a;
    public final String b;
    public final int c;

    public a60(int i, int i2, String str) {
        try {
            this.a = s64.a(i);
            this.b = str;
            this.c = i2;
        } catch (r64 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a60)) {
            return false;
        }
        a60 a60Var = (a60) obj;
        return k3f.a(this.a, a60Var.a) && k3f.a(this.b, a60Var.b) && k3f.a(Integer.valueOf(this.c), Integer.valueOf(a60Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        du9 du9Var = new du9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        spd spdVar = new spd((byte) 25, false);
        ((du9) du9Var.d).d = spdVar;
        du9Var.d = spdVar;
        spdVar.c = valueOf;
        spdVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            du9Var.B(str, "errorMessage");
        }
        return du9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        byte b = this.a.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(b);
        q6f.l(parcel, 3, this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.s(parcel, r);
    }
}
