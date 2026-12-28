// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ts6 implements hm7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ts6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                evh.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                evh.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                evh.f(z);
                break;
            case "auxiliary.tracks.map":
                evh.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // hm7
    public final dt4 a() {
        return null;
    }

    @Override // hm7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        evh.p("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = ss6.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ts6.class == obj.getClass()) {
            ts6 ts6Var = (ts6) obj;
            if (this.a.equals(ts6Var.a) && Arrays.equals(this.b, ts6Var.b) && this.c == ts6Var.c && this.d == ts6Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + du2.k(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder s = rh4.s("track types = ");
                new gx5(String.valueOf(',')).a(s, d.iterator());
                sb = s.toString();
            }
            sb = t7f.l0(bArr);
        } else if (i == 1) {
            sb = t7f.t(bArr);
        } else if (i == 23) {
            sb = String.valueOf(Float.intBitsToFloat(eph.c(bArr)));
        } else if (i == 67) {
            sb = String.valueOf(eph.c(bArr));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new z68(bArr).G());
            }
            sb = t7f.l0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return ss6.p("mdta: key=", str, ", value=", sb);
    }

    @Override // hm7
    public final void b(tz6 tz6Var) {
    }
}
