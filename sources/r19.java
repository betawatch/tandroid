// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class r19 extends c4 {
    public static final Parcelable.Creator<r19> CREATOR = new rid((byte) 2);
    public final wje a;
    public final String b;
    public final String c;
    public final String d;

    public r19(String str, byte[] bArr, String str2, String str3) {
        r0f.h(bArr);
        this.a = wje.o(bArr.length, bArr);
        r0f.h(str);
        this.b = str;
        this.c = str2;
        r0f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r19)) {
            return false;
        }
        r19 r19Var = (r19) obj;
        return nze.a(this.a, r19Var.a) && nze.a(this.b, r19Var.b) && nze.a(this.c, r19Var.c) && nze.a(this.d, r19Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder p = tn8.p("PublicKeyCredentialUserEntity{\n id=", hxd.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return b00.k(p, this.d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.c(parcel, 2, this.a.p());
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.l(parcel, 5, this.d);
        u2f.s(parcel, r);
    }
}
