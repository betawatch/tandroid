// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ns6 implements fm7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ns6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                a7f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                a7f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                a7f.f(z);
                break;
            case "auxiliary.tracks.map":
                a7f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // fm7
    public final fs4 a() {
        return null;
    }

    @Override // fm7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        a7f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = go4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ns6.class != obj.getClass()) {
            return false;
        }
        ns6 ns6Var = (ns6) obj;
        return this.a.equals(ns6Var.a) && Arrays.equals(this.b, ns6Var.b) && this.c == ns6Var.c && this.d == ns6Var.d;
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
                StringBuilder r = go4.r("track types = ");
                new y26(String.valueOf(',')).c(r, d.iterator());
                sb = r.toString();
            }
            sb = gmc.g0(bArr);
        } else if (i == 1) {
            sb = gmc.r(bArr);
        } else if (i == 23) {
            a7f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(v0f.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            a7f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(v0f.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new p68(bArr).G());
            }
            sb = gmc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return go4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // fm7
    public final void b(nz6 nz6Var) {
    }
}
