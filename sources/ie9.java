// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ie9 extends c4 {
    public static final Parcelable.Creator<ie9> CREATOR = new kff(24);
    public final String a;
    public final String b;
    public final vkg c;
    public final t70 d;
    public final s70 e;
    public final u70 f;
    public final q70 h;
    public final String n;

    public ie9(String str, String str2, byte[] bArr, t70 t70Var, s70 s70Var, u70 u70Var, q70 q70Var, String str3) {
        vkg o = bArr == null ? null : vkg.o(bArr.length, bArr);
        boolean z = false;
        t2h.a("Must provide a response object.", (t70Var != null && s70Var == null && u70Var == null) || (t70Var == null && s70Var != null && u70Var == null) || (t70Var == null && s70Var == null && u70Var != null));
        if (u70Var != null || (str != null && o != null)) {
            z = true;
        }
        t2h.a("Must provide id and rawId if not an error response.", z);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = t70Var;
        this.e = s70Var;
        this.f = u70Var;
        this.h = q70Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ie9)) {
            return false;
        }
        ie9 ie9Var = (ie9) obj;
        return m1h.a(this.a, ie9Var.a) && m1h.a(this.b, ie9Var.b) && m1h.a(this.c, ie9Var.c) && m1h.a(this.d, ie9Var.d) && m1h.a(this.e, ie9Var.e) && m1h.a(this.f, ie9Var.f) && m1h.a(this.h, ie9Var.h) && m1h.a(this.n, ie9Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        vkg vkgVar = this.c;
        String b = dzf.b(vkgVar == null ? null : vkgVar.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder m = uwb.m("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        cz6.w(m, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        cz6.w(m, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        m.append(valueOf4);
        m.append(", \n authenticatorAttachment='");
        m.append(this.n);
        m.append("'}");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ssg.a.a();
        throw null;
    }
}
