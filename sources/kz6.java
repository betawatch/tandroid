// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kz6 implements at7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public kz6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                tjf.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                tjf.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                tjf.f(z);
                break;
            case "auxiliary.tracks.map":
                tjf.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // at7
    public final gx4 a() {
        return null;
    }

    @Override // at7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        tjf.p("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = jz6.f(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kz6.class == obj.getClass()) {
            kz6 kz6Var = (kz6) obj;
            if (this.a.equals(kz6Var.a) && Arrays.equals(this.b, kz6Var.b) && this.c == kz6Var.c && this.d == kz6Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + yw2.k(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder s = pl4.s("track types = ");
                new jy2(String.valueOf(',')).a(s, d.iterator());
                sb = s.toString();
            }
            sb = swc.l0(bArr);
        } else if (i == 1) {
            sb = swc.t(bArr);
        } else if (i == 23) {
            sb = String.valueOf(Float.intBitsToFloat(hdf.c(bArr)));
        } else if (i == 67) {
            sb = String.valueOf(hdf.c(bArr));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new yd8(bArr).G());
            }
            sb = swc.l0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return jz6.o("mdta: key=", str, ", value=", sb);
    }

    @Override // at7
    public final void b(j67 j67Var) {
    }
}
