// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e70 extends f70 {
    public static final Parcelable.Creator<e70> CREATOR = new sjh((byte) 25);
    public final w74 a;
    public final String b;
    public final int c;

    public e70(int i, int i2, String str) {
        try {
            this.a = w74.a(i);
            this.b = str;
            this.c = i2;
        } catch (v74 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e70)) {
            return false;
        }
        e70 e70Var = (e70) obj;
        return tth.a(this.a, e70Var.a) && tth.a(this.b, e70Var.b) && tth.a(Integer.valueOf(this.c), Integer.valueOf(e70Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        y7g y7gVar = new y7g(getClass().getSimpleName(), (byte) 7);
        String valueOf = String.valueOf((int) this.a.a);
        weg wegVar = new weg((byte) 6);
        ((y7g) y7gVar.d).d = wegVar;
        y7gVar.d = wegVar;
        wegVar.b = valueOf;
        wegVar.c = "errorCode";
        String str = this.b;
        if (str != null) {
            y7gVar.c(str, "errorMessage");
        }
        return y7gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        byte b = this.a.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(b);
        wwh.l(parcel, 3, this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
