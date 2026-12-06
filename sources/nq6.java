// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nq6 implements pk7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public nq6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                u4f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                u4f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                u4f.f(z);
                break;
            case "auxiliary.tracks.map":
                u4f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // pk7
    public final or4 a() {
        return null;
    }

    @Override // pk7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        u4f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = xg4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nq6.class != obj.getClass()) {
            return false;
        }
        nq6 nq6Var = (nq6) obj;
        return this.a.equals(nq6Var.a) && Arrays.equals(this.b, nq6Var.b) && this.c == nq6Var.c && this.d == nq6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + gu2.i(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = xg4.r("track types = ");
                new xe3(String.valueOf(',')).a(r, d.iterator());
                sb = r.toString();
            }
            sb = dkc.g0(bArr);
        } else if (i == 1) {
            sb = dkc.r(bArr);
        } else if (i == 23) {
            u4f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(oye.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            u4f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(oye.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new r48(bArr).G());
            }
            sb = dkc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return xg4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // pk7
    public final void b(zx6 zx6Var) {
    }
}
