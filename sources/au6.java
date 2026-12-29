// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class au6 implements mn7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public au6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                wyh.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                wyh.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                wyh.f(z);
                break;
            case "auxiliary.tracks.map":
                wyh.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // mn7
    public final et4 a() {
        return null;
    }

    @Override // mn7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        wyh.p("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = zt6.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && au6.class == obj.getClass()) {
            au6 au6Var = (au6) obj;
            if (this.a.equals(au6Var.a) && Arrays.equals(this.b, au6Var.b) && this.c == au6Var.c && this.d == au6Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + eu2.k(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder s = sh4.s("track types = ");
                new hx5(String.valueOf(',')).a(s, d.iterator());
                sb = s.toString();
            }
            sb = lbf.l0(bArr);
        } else if (i == 1) {
            sb = lbf.t(bArr);
        } else if (i == 23) {
            sb = String.valueOf(Float.intBitsToFloat(xsh.c(bArr)));
        } else if (i == 67) {
            sb = String.valueOf(xsh.c(bArr));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new r88(bArr).G());
            }
            sb = lbf.l0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return zt6.p("mdta: key=", str, ", value=", sb);
    }

    @Override // mn7
    public final void b(a17 a17Var) {
    }
}
