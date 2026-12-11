// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tr6 implements il7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public tr6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                g5f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                g5f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                g5f.f(z);
                break;
            case "auxiliary.tracks.map":
                g5f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // il7
    public final sr4 a() {
        return null;
    }

    @Override // il7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        g5f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = ah4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tr6.class != obj.getClass()) {
            return false;
        }
        tr6 tr6Var = (tr6) obj;
        return this.a.equals(tr6Var.a) && Arrays.equals(this.b, tr6Var.b) && this.c == tr6Var.c && this.d == tr6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + ku2.i(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = ah4.r("track types = ");
                new c26(String.valueOf(',')).a(r, d.iterator());
                sb = r.toString();
            }
            sb = nkc.g0(bArr);
        } else if (i == 1) {
            sb = nkc.r(bArr);
        } else if (i == 23) {
            g5f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(aze.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            g5f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(aze.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new o58(bArr).G());
            }
            sb = nkc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return ah4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // il7
    public final void b(sy6 sy6Var) {
    }
}
