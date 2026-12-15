// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l60 extends m60 {
    public static final Parcelable.Creator<l60> CREATOR = new lxe((byte) 25);
    public final q74 a;
    public final String b;
    public final int c;

    public l60(int i, int i2, String str) {
        try {
            this.a = q74.a(i);
            this.b = str;
            this.c = i2;
        } catch (p74 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l60)) {
            return false;
        }
        l60 l60Var = (l60) obj;
        return l6f.a(this.a, l60Var.a) && l6f.a(this.b, l60Var.b) && l6f.a(Integer.valueOf(this.c), Integer.valueOf(l60Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        en9 en9Var = new en9(getClass().getSimpleName(), (byte) 28);
        String valueOf = String.valueOf((int) this.a.a);
        osd osdVar = new osd((byte) 27);
        ((en9) en9Var.d).d = osdVar;
        en9Var.d = osdVar;
        osdVar.c = valueOf;
        osdVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            en9Var.B(str, "errorMessage");
        }
        return en9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        byte b = this.a.a;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(b);
        q9f.l(parcel, 3, this.b);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q9f.s(parcel, r);
    }
}
