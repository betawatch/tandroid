// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class m29 extends c4 {
    public static final Parcelable.Creator<m29> CREATOR = new efd(24);
    public final String a;
    public final String b;
    public final yke c;
    public final l50 d;
    public final k50 e;
    public final m50 f;
    public final i50 h;
    public final String n;

    public m29(String str, String str2, byte[] bArr, l50 l50Var, k50 k50Var, m50 m50Var, i50 i50Var, String str3) {
        yke o = bArr == null ? null : yke.o(bArr.length, bArr);
        boolean z = false;
        w1f.a("Must provide a response object.", (l50Var != null && k50Var == null && m50Var == null) || (l50Var == null && k50Var != null && m50Var == null) || (l50Var == null && k50Var == null && m50Var != null));
        if (m50Var != null || (str != null && o != null)) {
            z = true;
        }
        w1f.a("Must provide id and rawId if not an error response.", z);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = l50Var;
        this.e = k50Var;
        this.f = m50Var;
        this.h = i50Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m29)) {
            return false;
        }
        m29 m29Var = (m29) obj;
        return r0f.a(this.a, m29Var.a) && r0f.a(this.b, m29Var.b) && r0f.a(this.c, m29Var.c) && r0f.a(this.d, m29Var.d) && r0f.a(this.e, m29Var.e) && r0f.a(this.f, m29Var.f) && r0f.a(this.h, m29Var.h) && r0f.a(this.n, m29Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        yke ykeVar = this.c;
        String b = kyd.b(ykeVar == null ? null : ykeVar.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder m = nsb.m("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        sw6.v(m, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        sw6.v(m, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        m.append(valueOf4);
        m.append(", \n authenticatorAttachment='");
        m.append(this.n);
        m.append("'}");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        vse.a.a();
        throw null;
    }
}
