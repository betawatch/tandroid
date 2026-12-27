// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rz6 implements kt7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public rz6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                i4h.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                i4h.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                i4h.f(z);
                break;
            case "auxiliary.tracks.map":
                i4h.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // kt7
    public final cx4 a() {
        return null;
    }

    @Override // kt7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        i4h.p("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = qz6.f(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rz6.class == obj.getClass()) {
            rz6 rz6Var = (rz6) obj;
            if (this.a.equals(rz6Var.a) && Arrays.equals(this.b, rz6Var.b) && this.c == rz6Var.c && this.d == rz6Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + sw2.k(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder s = kl4.s("track types = ");
                new dw3(String.valueOf(','), (byte) 1).a(s, d.iterator());
                sb = s.toString();
            }
            sb = ghe.l0(bArr);
        } else if (i == 1) {
            sb = ghe.t(bArr);
        } else if (i == 23) {
            sb = String.valueOf(Float.intBitsToFloat(wxg.c(bArr)));
        } else if (i == 67) {
            sb = String.valueOf(wxg.c(bArr));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new te8(bArr).G());
            }
            sb = ghe.l0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return qz6.o("mdta: key=", str, ", value=", sb);
    }

    @Override // kt7
    public final void b(r67 r67Var) {
    }
}
