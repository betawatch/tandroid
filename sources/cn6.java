// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cn6 implements ah7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public cn6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                yye.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                yye.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                yye.f(z);
                break;
            case "auxiliary.tracks.map":
                yye.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // ah7
    public final ip4 a() {
        return null;
    }

    @Override // ah7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        yye.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = me4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cn6.class != obj.getClass()) {
            return false;
        }
        cn6 cn6Var = (cn6) obj;
        return this.a.equals(cn6Var.a) && Arrays.equals(this.b, cn6Var.b) && this.c == cn6Var.c && this.d == cn6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + ks2.j(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = me4.r("track types = ");
                new px5(String.valueOf(','), (byte) 0).a(r, d.iterator());
                sb = r.toString();
            }
            sb = xec.g0(bArr);
        } else if (i == 1) {
            sb = xec.r(bArr);
        } else if (i == 23) {
            yye.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(vse.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            yye.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(vse.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new b08(bArr).G());
            }
            sb = xec.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return me4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // ah7
    public final void b(pu6 pu6Var) {
    }
}
