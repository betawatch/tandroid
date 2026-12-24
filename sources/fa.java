// default package

import android.net.Uri;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fa {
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
    public final s67[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;
    public final ga[] g;

    static {
        String str = ayc.a;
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

    public fa(int i2, int[] iArr, s67[] s67VarArr, long[] jArr, String[] strArr, ga[] gaVarArr) {
        Uri uri;
        int i3 = 0;
        alf.f(iArr.length == s67VarArr.length);
        alf.f(iArr.length == gaVarArr.length);
        this.a = i2;
        this.d = iArr;
        this.c = s67VarArr;
        this.e = jArr;
        this.b = new Uri[s67VarArr.length];
        while (true) {
            Uri[] uriArr = this.b;
            if (i3 >= uriArr.length) {
                this.f = strArr;
                this.g = gaVarArr;
                return;
            }
            s67 s67Var = s67VarArr[i3];
            if (s67Var == null) {
                uri = null;
            } else {
                n67 n67Var = s67Var.b;
                n67Var.getClass();
                uri = n67Var.a;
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
        if (obj == null || fa.class != obj.getClass()) {
            return false;
        }
        fa faVar = (fa) obj;
        return this.a == faVar.a && Arrays.equals(this.c, faVar.c) && Arrays.equals(this.d, faVar.d) && Arrays.equals(this.e, faVar.e) && Arrays.equals(this.f, faVar.f) && Arrays.equals(this.g, faVar.g);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.g) + ((((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31)) * 31;
    }
}
