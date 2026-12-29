// default package

import android.net.Uri;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class da {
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
    public final u07[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;
    public final ea[] g;

    static {
        String str = lbf.a;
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

    public da(int i2, int[] iArr, u07[] u07VarArr, long[] jArr, String[] strArr, ea[] eaVarArr) {
        Uri uri;
        int i3 = 0;
        wyh.f(iArr.length == u07VarArr.length);
        wyh.f(iArr.length == eaVarArr.length);
        this.a = i2;
        this.d = iArr;
        this.c = u07VarArr;
        this.e = jArr;
        this.b = new Uri[u07VarArr.length];
        while (true) {
            Uri[] uriArr = this.b;
            if (i3 >= uriArr.length) {
                this.f = strArr;
                this.g = eaVarArr;
                return;
            }
            u07 u07Var = u07VarArr[i3];
            if (u07Var == null) {
                uri = null;
            } else {
                p07 p07Var = u07Var.b;
                p07Var.getClass();
                uri = p07Var.a;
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
        if (obj == null || da.class != obj.getClass()) {
            return false;
        }
        da daVar = (da) obj;
        return this.a == daVar.a && Arrays.equals(this.c, daVar.c) && Arrays.equals(this.d, daVar.d) && Arrays.equals(this.e, daVar.e) && Arrays.equals(this.f, daVar.f) && Arrays.equals(this.g, daVar.g);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.g) + ((((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31)) * 31;
    }
}
