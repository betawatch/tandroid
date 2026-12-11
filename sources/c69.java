// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c69 extends c4 {
    public static final Parcelable.Creator<c69> CREATOR = new bnd(2);
    public final doe a;
    public final String b;
    public final String c;
    public final String d;

    public c69(String str, byte[] bArr, String str2, String str3) {
        f5f.h(bArr);
        this.a = doe.o(bArr.length, bArr);
        f5f.h(str);
        this.b = str;
        this.c = str2;
        f5f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c69)) {
            return false;
        }
        c69 c69Var = (c69) obj;
        return d4f.a(this.a, c69Var.a) && d4f.a(this.b, c69Var.b) && d4f.a(this.c, c69Var.c) && d4f.a(this.d, c69Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder p = zr8.p("PublicKeyCredentialUserEntity{\n id=", q1e.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return j10.k(p, this.d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.c(parcel, 2, this.a.p());
        i7f.l(parcel, 3, this.b);
        i7f.l(parcel, 4, this.c);
        i7f.l(parcel, 5, this.d);
        i7f.s(parcel, r);
    }
}
