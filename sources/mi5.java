// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mi5 {
    public final String a;
    public final Uri b;
    public final Uri c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final ArrayList h;
    public final boolean i;
    public final long j;
    public final long k;
    public final xp5 l;
    public final xp5 m;
    public final da9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public mi5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        d7i.f(uri == null ? uri2 != null : uri2 == null);
        this.a = str;
        this.b = uri;
        this.c = uri2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = arrayList;
        this.i = z;
        this.j = j5;
        this.k = j6;
        this.l = xp5.q(arrayList2);
        this.m = xp5.q(arrayList3);
        this.n = xp5.x(new mz2((byte) 27), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi5)) {
            return false;
        }
        mi5 mi5Var = (mi5) obj;
        return this.d == mi5Var.d && this.e == mi5Var.e && this.f == mi5Var.f && this.g == mi5Var.g && this.i == mi5Var.i && this.j == mi5Var.j && this.k == mi5Var.k && this.o == mi5Var.o && this.r == mi5Var.r && this.s == mi5Var.s && this.a.equals(mi5Var.a) && Objects.equals(this.b, mi5Var.b) && Objects.equals(this.c, mi5Var.c) && this.h.equals(mi5Var.h) && Objects.equals(this.l, mi5Var.l) && Objects.equals(this.m, mi5Var.m) && Objects.equals(this.n, mi5Var.n) && Objects.equals(this.p, mi5Var.p) && Objects.equals(this.q, mi5Var.q) && Objects.equals(this.t, mi5Var.t);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.h, Boolean.valueOf(this.i), Long.valueOf(this.j), Long.valueOf(this.k), this.l, this.m, this.n, Boolean.valueOf(this.o), this.p, this.q, Long.valueOf(this.r), Long.valueOf(this.s), this.t);
    }
}
