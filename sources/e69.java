// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e69 extends c4 {
    public static final Parcelable.Creator<e69> CREATOR = new rid(24);
    public final String a;
    public final String b;
    public final loe c;
    public final j60 d;
    public final i60 e;
    public final k60 f;
    public final g60 h;
    public final String n;

    public e69(String str, String str2, byte[] bArr, j60 j60Var, i60 i60Var, k60 k60Var, g60 g60Var, String str3) {
        loe o = bArr == null ? null : loe.o(bArr.length, bArr);
        boolean z = false;
        o5f.a("Must provide a response object.", (j60Var != null && i60Var == null && k60Var == null) || (j60Var == null && i60Var != null && k60Var == null) || (j60Var == null && i60Var == null && k60Var != null));
        if (k60Var != null || (str != null && o != null)) {
            z = true;
        }
        o5f.a("Must provide id and rawId if not an error response.", z);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = j60Var;
        this.e = i60Var;
        this.f = k60Var;
        this.h = g60Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e69)) {
            return false;
        }
        e69 e69Var = (e69) obj;
        return m4f.a(this.a, e69Var.a) && m4f.a(this.b, e69Var.b) && m4f.a(this.c, e69Var.c) && m4f.a(this.d, e69Var.d) && m4f.a(this.e, e69Var.e) && m4f.a(this.f, e69Var.f) && m4f.a(this.h, e69Var.h) && m4f.a(this.n, e69Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        loe loeVar = this.c;
        String b = x1e.b(loeVar == null ? null : loeVar.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = kwb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        j07.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        j07.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        iwe.a.b();
        throw null;
    }
}
