// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qe9 extends c4 {
    public static final Parcelable.Creator<qe9> CREATOR = new vjf(2);
    public final vkg a;
    public final String b;
    public final String c;
    public final String d;

    public qe9(String str, byte[] bArr, String str2, String str3) {
        t2h.h(bArr);
        this.a = vkg.o(bArr.length, bArr);
        t2h.h(str);
        this.b = str;
        this.c = str2;
        t2h.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qe9)) {
            return false;
        }
        qe9 qe9Var = (qe9) obj;
        return m1h.a(this.a, qe9Var.a) && m1h.a(this.b, qe9Var.b) && m1h.a(this.c, qe9Var.c) && m1h.a(this.d, qe9Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder p = g09.p("PublicKeyCredentialUserEntity{\n id=", dzf.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return w50.k(p, this.d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.c(parcel, 2, this.a.p());
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.c);
        s4h.l(parcel, 5, this.d);
        s4h.s(parcel, r);
    }
}
