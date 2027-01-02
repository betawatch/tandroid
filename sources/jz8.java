// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jz8 extends e4 {
    public static final Parcelable.Creator<jz8> CREATOR = new jig(24);
    public final String a;
    public final String b;
    public final tnh c;
    public final x60 d;
    public final w60 e;
    public final y60 f;
    public final u60 h;
    public final String n;

    public jz8(String str, String str2, byte[] bArr, x60 x60Var, w60 w60Var, y60 y60Var, u60 u60Var, String str3) {
        tnh o = bArr == null ? null : tnh.o(bArr.length, bArr);
        boolean z = false;
        c7i.a("Must provide a response object.", (x60Var != null && w60Var == null && y60Var == null) || (x60Var == null && w60Var != null && y60Var == null) || (x60Var == null && w60Var == null && y60Var != null));
        if (y60Var != null || (str != null && o != null)) {
            z = true;
        }
        c7i.a("Must provide id and rawId if not an error response.", z);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = x60Var;
        this.e = w60Var;
        this.f = y60Var;
        this.h = u60Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jz8)) {
            return false;
        }
        jz8 jz8Var = (jz8) obj;
        return y5i.a(this.a, jz8Var.a) && y5i.a(this.b, jz8Var.b) && y5i.a(this.c, jz8Var.c) && y5i.a(this.d, jz8Var.d) && y5i.a(this.e, jz8Var.e) && y5i.a(this.f, jz8Var.f) && y5i.a(this.h, jz8Var.h) && y5i.a(this.n, jz8Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        tnh tnhVar = this.c;
        String b = n2h.b(tnhVar == null ? null : tnhVar.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder n = dja.n("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        s98.r(n, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        s98.r(n, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        n.append(valueOf4);
        n.append(", \n authenticatorAttachment='");
        n.append(this.n);
        n.append("'}");
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        pvh.a.a();
        throw null;
    }
}
