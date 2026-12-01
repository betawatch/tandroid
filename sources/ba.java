// default package

import android.net.Uri;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ba {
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
    public final jw6[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;
    public final ca[] g;

    static {
        String str = jhc.a;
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

    public ba(int i2, int[] iArr, jw6[] jw6VarArr, long[] jArr, String[] strArr, ca[] caVarArr) {
        Uri uri;
        int i3 = 0;
        x1f.f(iArr.length == jw6VarArr.length);
        x1f.f(iArr.length == caVarArr.length);
        this.a = i2;
        this.d = iArr;
        this.c = jw6VarArr;
        this.e = jArr;
        this.b = new Uri[jw6VarArr.length];
        while (true) {
            Uri[] uriArr = this.b;
            if (i3 >= uriArr.length) {
                this.f = strArr;
                this.g = caVarArr;
                return;
            }
            jw6 jw6Var = jw6VarArr[i3];
            if (jw6Var == null) {
                uri = null;
            } else {
                ew6 ew6Var = jw6Var.b;
                ew6Var.getClass();
                uri = ew6Var.a;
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
        if (obj == null || ba.class != obj.getClass()) {
            return false;
        }
        ba baVar = (ba) obj;
        return this.a == baVar.a && Arrays.equals(this.c, baVar.c) && Arrays.equals(this.d, baVar.d) && Arrays.equals(this.e, baVar.e) && Arrays.equals(this.f, baVar.f) && Arrays.equals(this.g, baVar.g);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.g) + ((((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31)) * 31;
    }
}
