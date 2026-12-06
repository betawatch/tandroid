// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f60 extends g60 {
    public static final Parcelable.Creator<f60> CREATOR = new tue((byte) 25);
    public final w64 a;
    public final String b;
    public final int c;

    public f60(int i, int i2, String str) {
        try {
            this.a = w64.a(i);
            this.b = str;
            this.c = i2;
        } catch (v64 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f60)) {
            return false;
        }
        f60 f60Var = (f60) obj;
        return o3f.a(this.a, f60Var.a) && o3f.a(this.b, f60Var.b) && o3f.a(Integer.valueOf(this.c), Integer.valueOf(f60Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        ou9 ou9Var = new ou9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        wpd wpdVar = new wpd((byte) 25, false);
        ((ou9) ou9Var.d).d = wpdVar;
        ou9Var.d = wpdVar;
        wpdVar.c = valueOf;
        wpdVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            ou9Var.B(str, "errorMessage");
        }
        return ou9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        byte b = this.a.a;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(b);
        u6f.l(parcel, 3, this.b);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u6f.s(parcel, r);
    }
}
