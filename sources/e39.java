// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class e39 extends c4 {
    public static final Parcelable.Creator<e39> CREATOR = new dgd(24);
    public final String a;
    public final String b;
    public final xle c;
    public final z50 d;
    public final y50 e;
    public final a60 f;
    public final w50 h;
    public final String n;

    public e39(String str, String str2, byte[] bArr, z50 z50Var, y50 y50Var, a60 a60Var, w50 w50Var, String str3) {
        xle o = bArr == null ? null : xle.o(bArr.length, bArr);
        boolean z = false;
        u2f.a("Must provide a response object.", (z50Var != null && y50Var == null && a60Var == null) || (z50Var == null && y50Var != null && a60Var == null) || (z50Var == null && y50Var == null && a60Var != null));
        if (a60Var != null || (str != null && o != null)) {
            z = true;
        }
        u2f.a("Must provide id and rawId if not an error response.", z);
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
        if (!(obj instanceof e39)) {
            return false;
        }
        e39 e39Var = (e39) obj;
        return p1f.a(this.a, e39Var.a) && p1f.a(this.b, e39Var.b) && p1f.a(this.c, e39Var.c) && p1f.a(this.d, e39Var.d) && p1f.a(this.e, e39Var.e) && p1f.a(this.f, e39Var.f) && p1f.a(this.h, e39Var.h) && p1f.a(this.n, e39Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        xle xleVar = this.c;
        String b = kzd.b(xleVar == null ? null : xleVar.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = zzb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        x07.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        x07.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ute.a.b();
        throw null;
    }
}
