// default package

import android.net.Uri;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ea {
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
    public final tx6[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;
    public final fa[] g;

    static {
        String str = dkc.a;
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

    public ea(int i2, int[] iArr, tx6[] tx6VarArr, long[] jArr, String[] strArr, fa[] faVarArr) {
        Uri uri;
        int i3 = 0;
        u4f.f(iArr.length == tx6VarArr.length);
        u4f.f(iArr.length == faVarArr.length);
        this.a = i2;
        this.d = iArr;
        this.c = tx6VarArr;
        this.e = jArr;
        this.b = new Uri[tx6VarArr.length];
        while (true) {
            Uri[] uriArr = this.b;
            if (i3 >= uriArr.length) {
                this.f = strArr;
                this.g = faVarArr;
                return;
            }
            tx6 tx6Var = tx6VarArr[i3];
            if (tx6Var == null) {
                uri = null;
            } else {
                ox6 ox6Var = tx6Var.b;
                ox6Var.getClass();
                uri = ox6Var.a;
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
        if (obj == null || ea.class != obj.getClass()) {
            return false;
        }
        ea eaVar = (ea) obj;
        return this.a == eaVar.a && Arrays.equals(this.c, eaVar.c) && Arrays.equals(this.d, eaVar.d) && Arrays.equals(this.e, eaVar.e) && Arrays.equals(this.f, eaVar.f) && Arrays.equals(this.g, eaVar.g);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.g) + ((((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31)) * 31;
    }
}
