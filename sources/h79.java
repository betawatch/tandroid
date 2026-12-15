// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class h79 extends c4 {
    public static final Parcelable.Creator<h79> CREATOR = new fpd(2);
    public final iqe a;
    public final String b;
    public final String c;
    public final String d;

    public h79(String str, byte[] bArr, String str2, String str3) {
        l7f.h(bArr);
        this.a = iqe.o(bArr.length, bArr);
        l7f.h(str);
        this.b = str;
        this.c = str2;
        l7f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h79)) {
            return false;
        }
        h79 h79Var = (h79) obj;
        return j6f.a(this.a, h79Var.a) && j6f.a(this.b, h79Var.b) && j6f.a(this.c, h79Var.c) && j6f.a(this.d, h79Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder p = dt8.p("PublicKeyCredentialUserEntity{\n id=", u3e.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return o40.l(p, this.d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.c(parcel, 2, this.a.p());
        o9f.l(parcel, 3, this.b);
        o9f.l(parcel, 4, this.c);
        o9f.l(parcel, 5, this.d);
        o9f.s(parcel, r);
    }
}
