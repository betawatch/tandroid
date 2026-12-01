// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dp6 implements ej7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public dp6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                x1f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                x1f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                x1f.f(z);
                break;
            case "auxiliary.tracks.map":
                x1f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // ej7
    public final kq4 a() {
        return null;
    }

    @Override // ej7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        x1f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = of4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dp6.class != obj.getClass()) {
            return false;
        }
        dp6 dp6Var = (dp6) obj;
        return this.a.equals(dp6Var.a) && Arrays.equals(this.b, dp6Var.b) && this.c == dp6Var.c && this.d == dp6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + et2.j(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder s = of4.s("track types = ");
                new yd3(String.valueOf(','), (byte) 1).a(s, d.iterator());
                sb = s.toString();
            }
            sb = jhc.g0(bArr);
        } else if (i == 1) {
            sb = jhc.r(bArr);
        } else if (i == 23) {
            x1f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(vve.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            x1f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(vve.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new m28(bArr).G());
            }
            sb = jhc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return of4.r("mdta: key=", str, ", value=", sb);
    }

    @Override // ej7
    public final void b(pw6 pw6Var) {
    }
}
