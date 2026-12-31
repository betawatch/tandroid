// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class eq6 implements gj7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public eq6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                a7i.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                a7i.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                a7i.f(z);
                break;
            case "auxiliary.tracks.map":
                a7i.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // gj7
    public final qq4 a() {
        return null;
    }

    @Override // gj7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        a7i.p("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = zo6.h(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && eq6.class == obj.getClass()) {
            eq6 eq6Var = (eq6) obj;
            if (this.a.equals(eq6Var.a) && Arrays.equals(this.b, eq6Var.b) && this.c == eq6Var.c && this.d == eq6Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + os2.k(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder t = of4.t("track types = ");
                new xt2(String.valueOf(',')).c(t, d.iterator());
                sb = t.toString();
            }
            sb = pjf.l0(bArr);
        } else if (i == 1) {
            sb = pjf.t(bArr);
        } else if (i == 23) {
            sb = String.valueOf(Float.intBitsToFloat(h1i.c(bArr)));
        } else if (i == 67) {
            sb = String.valueOf(h1i.c(bArr));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new h48(bArr).G());
            }
            sb = pjf.l0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return zo6.p("mdta: key=", str, ", value=", sb);
    }

    @Override // gj7
    public final void b(cx6 cx6Var) {
    }
}
