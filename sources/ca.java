// default package

import android.net.Uri;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ca {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public final int a;
    public final Uri[] b;
    public final bx6[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;
    public final da[] g;

    static {
        String str = gic.a;
        h = "0";
        i = "1";
        j = "2";
        k = "3";
        l = "4";
        m = "5";
        n = "6";
        o = "7";
        p = "8";
        q = "9";
        r = "a";
        s = "b";
    }

    public ca(int i2, int[] iArr, bx6[] bx6VarArr, long[] jArr, String[] strArr, da[] daVarArr) {
        Uri uri;
        int i3 = 0;
        v2f.f(iArr.length == bx6VarArr.length);
        v2f.f(iArr.length == daVarArr.length);
        this.a = i2;
        this.d = iArr;
        this.c = bx6VarArr;
        this.e = jArr;
        this.b = new Uri[bx6VarArr.length];
        while (true) {
            Uri[] uriArr = this.b;
            if (i3 >= uriArr.length) {
                this.f = strArr;
                this.g = daVarArr;
                return;
            }
            bx6 bx6Var = bx6VarArr[i3];
            if (bx6Var == null) {
                uri = null;
            } else {
                ww6 ww6Var = bx6Var.b;
                ww6Var.getClass();
                uri = ww6Var.a;
            }
            uriArr[i3] = uri;
            i3++;
        }
    }

    public final int a(int i2) {
        int i3;
        int i4 = i2 + 1;
        while (true) {
            int[] iArr = this.d;
            if (i4 >= iArr.length || (i3 = iArr[i4]) == 0 || i3 == 1) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ca.class != obj.getClass()) {
            return false;
        }
        ca caVar = (ca) obj;
        return this.a == caVar.a && Arrays.equals(this.c, caVar.c) && Arrays.equals(this.d, caVar.d) && Arrays.equals(this.e, caVar.e) && Arrays.equals(this.f, caVar.f) && Arrays.equals(this.g, caVar.g);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.g) + ((((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31)) * 31;
    }
}
