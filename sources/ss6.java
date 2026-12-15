// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ss6 implements lm7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ss6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                o7f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                o7f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                o7f.f(z);
                break;
            case "auxiliary.tracks.map":
                o7f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // lm7
    public final is4 a() {
        return null;
    }

    @Override // lm7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        o7f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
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
        if (obj == null || ss6.class != obj.getClass()) {
            return false;
        }
        ss6 ss6Var = (ss6) obj;
        return this.a.equals(ss6Var.a) && Arrays.equals(this.b, ss6Var.b) && this.c == ss6Var.c && this.d == ss6Var.d;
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
                new d36(String.valueOf(',')).c(r, d.iterator());
                sb = r.toString();
            }
            sb = smc.g0(bArr);
        } else if (i == 1) {
            sb = smc.r(bArr);
        } else if (i == 23) {
            o7f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(j1f.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            o7f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(j1f.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new v68(bArr).G());
            }
            sb = smc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return jo4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
    }
}
