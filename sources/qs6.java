// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qs6 implements jm7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public qs6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                m7f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                m7f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                m7f.f(z);
                break;
            case "auxiliary.tracks.map":
                m7f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // jm7
    public final is4 a() {
        return null;
    }

    @Override // jm7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        m7f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = jo4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qs6.class != obj.getClass()) {
            return false;
        }
        qs6 qs6Var = (qs6) obj;
        return this.a.equals(qs6Var.a) && Arrays.equals(this.b, qs6Var.b) && this.c == qs6Var.c && this.d == qs6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + zu2.h(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = jo4.r("track types = ");
                new b36(String.valueOf(',')).c(r, d.iterator());
                sb = r.toString();
            }
            sb = pmc.g0(bArr);
        } else if (i == 1) {
            sb = pmc.r(bArr);
        } else if (i == 23) {
            m7f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(h1f.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            m7f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(h1f.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new t68(bArr).G());
            }
            sb = pmc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return jo4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // jm7
    public final void b(rz6 rz6Var) {
    }
}
