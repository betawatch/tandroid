// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cp6 implements ej7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public cp6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                y1f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                y1f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                y1f.f(z);
                break;
            case "auxiliary.tracks.map":
                y1f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // ej7
    public final jq4 a() {
        return null;
    }

    @Override // ej7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        y1f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = nf4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cp6.class != obj.getClass()) {
            return false;
        }
        cp6 cp6Var = (cp6) obj;
        return this.a.equals(cp6Var.a) && Arrays.equals(this.b, cp6Var.b) && this.c == cp6Var.c && this.d == cp6Var.d;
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
                StringBuilder s = nf4.s("track types = ");
                new yd3(String.valueOf(','), (byte) 1).a(s, d.iterator());
                sb = s.toString();
            }
            sb = mhc.g0(bArr);
        } else if (i == 1) {
            sb = mhc.r(bArr);
        } else if (i == 23) {
            y1f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(wve.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            y1f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(wve.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new n28(bArr).G());
            }
            sb = mhc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return nf4.r("mdta: key=", str, ", value=", sb);
    }

    @Override // ej7
    public final void b(ow6 ow6Var) {
    }
}
