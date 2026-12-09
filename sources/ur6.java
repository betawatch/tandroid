// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ur6 implements vl7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ur6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                p5f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                p5f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                p5f.f(z);
                break;
            case "auxiliary.tracks.map":
                p5f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // vl7
    public final ur4 a() {
        return null;
    }

    @Override // vl7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        p5f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = bh4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ur6.class != obj.getClass()) {
            return false;
        }
        ur6 ur6Var = (ur6) obj;
        return this.a.equals(ur6Var.a) && Arrays.equals(this.b, ur6Var.b) && this.c == ur6Var.c && this.d == ur6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + lu2.i(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = bh4.r("track types = ");
                new e26(String.valueOf(',')).a(r, d.iterator());
                sb = r.toString();
            }
            sb = wkc.g0(bArr);
        } else if (i == 1) {
            sb = wkc.r(bArr);
        } else if (i == 23) {
            p5f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(jze.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            p5f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(jze.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new z58(bArr).G());
            }
            sb = wkc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return bh4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // vl7
    public final void b(ez6 ez6Var) {
    }
}
