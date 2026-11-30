// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a09 extends c4 {
    public static final Parcelable.Creator<a09> CREATOR = new jcd(24);
    public final String a;
    public final String b;
    public final die c;
    public final b50 d;
    public final a50 e;
    public final c50 f;
    public final y40 h;
    public final String n;

    public a09(String str, String str2, byte[] bArr, b50 b50Var, a50 a50Var, c50 c50Var, y40 y40Var, String str3) {
        die o = bArr == null ? null : die.o(bArr.length, bArr);
        boolean z = false;
        vye.a("Must provide a response object.", (b50Var != null && a50Var == null && c50Var == null) || (b50Var == null && a50Var != null && c50Var == null) || (b50Var == null && a50Var == null && c50Var != null));
        if (c50Var != null || (str != null && o != null)) {
            z = true;
        }
        vye.a("Must provide id and rawId if not an error response.", z);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = b50Var;
        this.e = a50Var;
        this.f = c50Var;
        this.h = y40Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a09)) {
            return false;
        }
        a09 a09Var = (a09) obj;
        return txe.a(this.a, a09Var.a) && txe.a(this.b, a09Var.b) && txe.a(this.c, a09Var.c) && txe.a(this.d, a09Var.d) && txe.a(this.e, a09Var.e) && txe.a(this.f, a09Var.f) && txe.a(this.h, a09Var.h) && txe.a(this.n, a09Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        die dieVar = this.c;
        String b = ivd.b(dieVar == null ? null : dieVar.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = mqb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        uv6.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        uv6.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        bqe.a.a();
        throw null;
    }
}
