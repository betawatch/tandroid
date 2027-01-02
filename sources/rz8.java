// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rz8 extends e4 {
    public static final Parcelable.Creator<rz8> CREATOR = new wmg((byte) 2);
    public final tnh a;
    public final String b;
    public final String c;
    public final String d;

    public rz8(String str, byte[] bArr, String str2, String str3) {
        c7i.h(bArr);
        this.a = tnh.o(bArr.length, bArr);
        c7i.h(str);
        this.b = str;
        this.c = str2;
        c7i.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rz8)) {
            return false;
        }
        rz8 rz8Var = (rz8) obj;
        return y5i.a(this.a, rz8Var.a) && y5i.a(this.b, rz8Var.b) && y5i.a(this.c, rz8Var.c) && y5i.a(this.d, rz8Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder p = qm8.p("PublicKeyCredentialUserEntity{\n id=", n2h.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return b50.k(p, this.d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.c(parcel, 2, this.a.p());
        c9i.l(parcel, 3, this.b);
        c9i.l(parcel, 4, this.c);
        c9i.l(parcel, 5, this.d);
        c9i.s(parcel, r);
    }
}
