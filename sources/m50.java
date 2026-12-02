// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class m50 extends n50 {
    public static final Parcelable.Creator<m50> CREATOR = new ase((byte) 25);
    public final x54 a;
    public final String b;
    public final int c;

    public m50(int i, int i2, String str) {
        try {
            this.a = x54.a(i);
            this.b = str;
            this.c = i2;
        } catch (w54 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m50)) {
            return false;
        }
        m50 m50Var = (m50) obj;
        return s0f.a(this.a, m50Var.a) && s0f.a(this.b, m50Var.b) && s0f.a(Integer.valueOf(this.c), Integer.valueOf(m50Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        is9 is9Var = new is9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        dnd dndVar = new dnd((byte) 25, false);
        ((is9) is9Var.d).d = dndVar;
        is9Var.d = dndVar;
        dndVar.c = valueOf;
        dndVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            is9Var.B(str, "errorMessage");
        }
        return is9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        byte b = this.a.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(b);
        y3f.l(parcel, 3, this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        y3f.s(parcel, r);
    }
}
