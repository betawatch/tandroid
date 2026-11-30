// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fo6 implements di7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public fo6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                u0f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                u0f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                u0f.f(z);
                break;
            case "auxiliary.tracks.map":
                u0f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // di7
    public final np4 a() {
        return null;
    }

    @Override // di7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        u0f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = se4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fo6.class != obj.getClass()) {
            return false;
        }
        fo6 fo6Var = (fo6) obj;
        return this.a.equals(fo6Var.a) && Arrays.equals(this.b, fo6Var.b) && this.c == fo6Var.c && this.d == fo6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + ls2.j(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder s = se4.s("track types = ");
                new sy5(String.valueOf(','), (byte) 0).a(s, d.iterator());
                sb = s.toString();
            }
            sb = egc.g0(bArr);
        } else if (i == 1) {
            sb = egc.r(bArr);
        } else if (i == 23) {
            u0f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(que.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            u0f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(que.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new i18(bArr).G());
            }
            sb = egc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return se4.r("mdta: key=", str, ", value=", sb);
    }

    @Override // di7
    public final void b(rv6 rv6Var) {
    }
}
