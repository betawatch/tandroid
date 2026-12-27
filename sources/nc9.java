// default package

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nc9 implements nn6 {
    public final /* synthetic */ qc9 H;
    public final Uri b;
    public final kkb c;
    public final fa7 d;
    public final qc9 e;
    public final ew2 f;
    public volatile boolean n;
    public long s;
    public m4e x;
    public boolean y;
    public final p41 h = new p41();
    public boolean r = true;
    public final long a = in6.h.getAndIncrement();
    public jc3 w = b(0, null);

    public nc9(qc9 qc9Var, Uri uri, dc3 dc3Var, fa7 fa7Var, qc9 qc9Var2, ew2 ew2Var) {
        this.H = qc9Var;
        this.b = uri;
        this.c = new kkb(dc3Var);
        this.d = fa7Var;
        this.e = qc9Var2;
        this.f = ew2Var;
    }

    @Override // nn6
    public final void a() {
        vb3 vb3Var;
        lf4 lf4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                jc3 b = b(j, str);
                this.w = b;
                long open = this.c.open(b);
                if (this.n) {
                    return;
                }
                List list = (List) this.c.a.getResponseHeaders().get("ETag");
                str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                if (open != -1) {
                    open += j;
                    qc9 qc9Var = this.H;
                    qc9Var.L.post(new kc9(qc9Var, (byte) 0));
                }
                long j2 = open;
                this.H.N = sx5.d(this.c.a.getResponseHeaders());
                kkb kkbVar = this.c;
                sx5 sx5Var = this.H.N;
                if (sx5Var == null || (i = sx5Var.f) == -1) {
                    vb3Var = kkbVar;
                } else {
                    vb3Var = new qx5(kkbVar, i, this);
                    m4e z = this.H.z(new pc9(0, true));
                    this.x = z;
                    z.g(qc9.p0);
                }
                this.d.Z(vb3Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.H.N != null && (lf4Var = (lf4) this.d.c) != null) {
                    lf4 a = lf4Var.a();
                    if (a instanceof ru7) {
                        ((ru7) a).t = true;
                    }
                }
                if (this.r) {
                    fa7 fa7Var = this.d;
                    long j3 = this.s;
                    lf4 lf4Var2 = (lf4) fa7Var.c;
                    lf4Var2.getClass();
                    lf4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        this.f.a();
                        fa7 fa7Var2 = this.d;
                        p41 p41Var = this.h;
                        lf4 lf4Var3 = (lf4) fa7Var2.c;
                        lf4Var3.getClass();
                        og3 og3Var = (og3) fa7Var2.d;
                        og3Var.getClass();
                        i2 = lf4Var3.b(og3Var, p41Var);
                        long O = this.d.O();
                        if (O > this.H.s + j) {
                            this.f.d();
                            qc9 qc9Var2 = this.H;
                            qc9Var2.L.post(qc9Var2.K);
                            j = O;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                xng.a(this.c);
            } finally {
                if (i2 != 1 && this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                xng.a(this.c);
            }
        }
    }

    public final jc3 b(long j, String str) {
        Map map = qc9.o0;
        if (str != null && !str.startsWith("W/")) {
            jr jrVar = new jr(4);
            jrVar.y(map.entrySet());
            jrVar.x("If-Range", str);
            map = jrVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.H.r;
        Uri uri = this.b;
        v2h.l(uri, "The uri must be set.");
        return new jc3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override // nn6
    public final void p() {
        this.n = true;
    }
}
