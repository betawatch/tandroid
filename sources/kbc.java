// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kbc {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final Object p = new Object();
    public static final d67 q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public Object a = p;
    public d67 b = q;
    public Object c;
    public long d;
    public long e;
    public long f;
    public boolean g;
    public boolean h;
    public x57 i;
    public boolean j;
    public long k;
    public long l;
    public int m;
    public int n;
    public long o;

    static {
        q57 q57Var = new q57();
        q57Var.b = "androidx.media3.common.Timeline";
        q57Var.e = Uri.EMPTY;
        q = q57Var.a();
        r = "1";
        s = "2";
        t = "3";
        u = "4";
        v = "5";
        w = "6";
        x = "7";
        y = "8";
        z = "9";
        A = "a";
        B = "b";
        C = "c";
        D = "d";
        E = "e";
    }

    public final boolean a() {
        return this.i != null;
    }

    public final void b(Object obj, d67 d67Var, Object obj2, long j, long j2, long j3, boolean z2, boolean z3, x57 x57Var, long j4, long j5, int i, int i2, long j6) {
        this.a = obj;
        if (d67Var == null) {
            d67Var = q;
        }
        this.b = d67Var;
        this.c = obj2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z2;
        this.h = z3;
        this.i = x57Var;
        this.k = j4;
        this.l = j5;
        this.m = i;
        this.n = i2;
        this.o = j6;
        this.j = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kbc.class.equals(obj.getClass())) {
            return false;
        }
        kbc kbcVar = (kbc) obj;
        return Objects.equals(this.a, kbcVar.a) && Objects.equals(this.b, kbcVar.b) && Objects.equals(this.c, kbcVar.c) && Objects.equals(this.i, kbcVar.i) && this.d == kbcVar.d && this.e == kbcVar.e && this.f == kbcVar.f && this.g == kbcVar.g && this.h == kbcVar.h && this.j == kbcVar.j && this.k == kbcVar.k && this.l == kbcVar.l && this.m == kbcVar.m && this.n == kbcVar.n && this.o == kbcVar.o;
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + ((this.a.hashCode() + v28.t3) * 31)) * 31;
        Object obj = this.c;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        x57 x57Var = this.i;
        int hashCode3 = (hashCode2 + (x57Var != null ? x57Var.hashCode() : 0)) * 31;
        long j = this.d;
        int i = (hashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31;
        long j4 = this.k;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.l;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.m) * 31) + this.n) * 31;
        long j6 = this.o;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
