// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hq6 implements jk7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public hq6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                q4f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                q4f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                q4f.f(z);
                break;
            case "auxiliary.tracks.map":
                q4f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // jk7
    public final mr4 a() {
        return null;
    }

    @Override // jk7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        q4f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = tg4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hq6.class != obj.getClass()) {
            return false;
        }
        hq6 hq6Var = (hq6) obj;
        return this.a.equals(hq6Var.a) && Arrays.equals(this.b, hq6Var.b) && this.c == hq6Var.c && this.d == hq6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + zt2.j(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder s = tg4.s("track types = ");
                new re3(String.valueOf(','), (byte) 1).c(s, d.iterator());
                sb = s.toString();
            }
            sb = wjc.g0(bArr);
        } else if (i == 1) {
            sb = wjc.r(bArr);
        } else if (i == 23) {
            q4f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(kye.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            q4f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(kye.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new l48(bArr).G());
            }
            sb = wjc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return tg4.r("mdta: key=", str, ", value=", sb);
    }

    @Override // jk7
    public final void b(tx6 tx6Var) {
    }
}
