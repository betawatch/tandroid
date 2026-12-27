// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dz6 implements ws7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public dz6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                v2h.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                v2h.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                v2h.f(z);
                break;
            case "auxiliary.tracks.map":
                v2h.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        v2h.p("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = cz6.f(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dz6.class == obj.getClass()) {
            dz6 dz6Var = (dz6) obj;
            if (this.a.equals(dz6Var.a) && Arrays.equals(this.b, dz6Var.b) && this.c == dz6Var.c && this.d == dz6Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + rw2.k(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder s = jl4.s("track types = ");
                new cw3(String.valueOf(','), (byte) 1).a(s, d.iterator());
                sb = s.toString();
            }
            sb = ufe.l0(bArr);
        } else if (i == 1) {
            sb = ufe.t(bArr);
        } else if (i == 23) {
            sb = String.valueOf(Float.intBitsToFloat(lwg.c(bArr)));
        } else if (i == 67) {
            sb = String.valueOf(lwg.c(bArr));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new td8(bArr).G());
            }
            sb = ufe.l0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return cz6.o("mdta: key=", str, ", value=", sb);
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
