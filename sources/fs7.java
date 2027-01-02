// default package

import android.net.Uri;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fs7 {
    public final int a;
    public final long b;
    public final long c;
    public final boolean d;
    public final String e;
    public final w8d f;
    public final jlb g;
    public final wq7 h;
    public final String i;
    public final /* synthetic */ long j;
    public final /* synthetic */ String k;
    public final /* synthetic */ long[] l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Uri n;
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ is7 t;

    /* JADX WARN: Multi-variable type inference failed */
    public fs7(is7 is7Var, int i, long j, boolean z, long j2, String str, w8d w8dVar, jlb jlbVar, wq7 wq7Var, String str2, long j3, String str3, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.t = is7Var;
        this.j = j3;
        this.k = str3;
        this.l = jArr;
        this.m = i2;
        this.n = uri;
        this.o = i3;
        this.p = z2;
        this.q = z3;
        this.r = z4;
        this.s = i4;
        this.a = i;
        this.e = str;
        this.f = w8dVar;
        this.g = jlbVar;
        this.h = wq7Var;
        this.b = j;
        this.d = z;
        this.c = j2;
        this.i = str2;
    }

    public final void a() {
        wq7 wq7Var = this.h;
        boolean z = i21.a;
        int i = this.a;
        if (z) {
            StringBuilder m = dja.m(i, "show dialog notification with id ", " ");
            m.append(this.b);
            m.append(" user=");
            m.append(this.f);
            m.append(" chat=");
            m.append(this.g);
            xc4.l(m.toString());
        }
        try {
            is7.p0.e(null, i, wq7Var.b());
        } catch (SecurityException e) {
            xc4.g(e, true);
            this.t.U(wq7Var, this.b, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
        }
    }
}
