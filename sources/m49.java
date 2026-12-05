// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class m49 extends c4 {
    public static final Parcelable.Creator<m49> CREATOR = new shd(24);
    public final String a;
    public final String b;
    public final mne c;
    public final z50 d;
    public final y50 e;
    public final a60 f;
    public final w50 h;
    public final String n;

    public m49(String str, String str2, byte[] bArr, z50 z50Var, y50 y50Var, a60 a60Var, w50 w50Var, String str3) {
        mne o = bArr == null ? null : mne.o(bArr.length, bArr);
        boolean z = false;
        n4f.a("Must provide a response object.", (z50Var != null && y50Var == null && a60Var == null) || (z50Var == null && y50Var != null && a60Var == null) || (z50Var == null && y50Var == null && a60Var != null));
        if (a60Var != null || (str != null && o != null)) {
            z = true;
        }
        n4f.a("Must provide id and rawId if not an error response.", z);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = z50Var;
        this.e = y50Var;
        this.f = a60Var;
        this.h = w50Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m49)) {
            return false;
        }
        m49 m49Var = (m49) obj;
        return k3f.a(this.a, m49Var.a) && k3f.a(this.b, m49Var.b) && k3f.a(this.c, m49Var.c) && k3f.a(this.d, m49Var.d) && k3f.a(this.e, m49Var.e) && k3f.a(this.f, m49Var.f) && k3f.a(this.h, m49Var.h) && k3f.a(this.n, m49Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        mne mneVar = this.c;
        String b = a1e.b(mneVar == null ? null : mneVar.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder m = wub.m("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        wx6.v(m, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        wx6.v(m, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        m.append(valueOf4);
        m.append(", \n authenticatorAttachment='");
        m.append(this.n);
        m.append("'}");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        kve.a.a();
        throw null;
    }
}
