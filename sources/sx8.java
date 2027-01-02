// default package

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sx8 implements xb6 {
    public final /* synthetic */ vx8 H;
    public final Uri b;
    public final wza c;
    public final yy6 d;
    public final vx8 e;
    public final fr2 f;
    public volatile boolean n;
    public long s;
    public p8f x;
    public boolean y;
    public final y21 h = new y21();
    public boolean r = true;
    public final long a = sb6.h.getAndIncrement();
    public v63 w = c(0, null);

    public sx8(vx8 vx8Var, Uri uri, p63 p63Var, yy6 yy6Var, vx8 vx8Var2, fr2 fr2Var) {
        this.H = vx8Var;
        this.b = uri;
        this.c = new wza(p63Var);
        this.d = yy6Var;
        this.e = vx8Var2;
        this.f = fr2Var;
    }

    @Override // xb6
    public final void a() {
        h63 h63Var;
        e84 e84Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                v63 c = c(j, str);
                this.w = c;
                long open = this.c.open(c);
                if (this.n) {
                    return;
                }
                List list = (List) this.c.a.getResponseHeaders().get("ETag");
                str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                if (open != -1) {
                    open += j;
                    vx8 vx8Var = this.H;
                    vx8Var.L.post(new px8(vx8Var, (byte) 0));
                }
                long j2 = open;
                this.H.N = cn5.d(this.c.a.getResponseHeaders());
                wza wzaVar = this.c;
                cn5 cn5Var = this.H.N;
                if (cn5Var == null || (i = cn5Var.f) == -1) {
                    h63Var = wzaVar;
                } else {
                    h63Var = new an5(wzaVar, i, this);
                    p8f z = this.H.z(new ux8(0, true));
                    this.x = z;
                    z.g(vx8.p0);
                }
                this.d.U(h63Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.H.N != null && (e84Var = (e84) this.d.c) != null) {
                    e84 a = e84Var.a();
                    if (a instanceof mi7) {
                        ((mi7) a).t = true;
                    }
                }
                if (this.r) {
                    yy6 yy6Var = this.d;
                    long j3 = this.s;
                    e84 e84Var2 = (e84) yy6Var.c;
                    e84Var2.getClass();
                    e84Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        this.f.a();
                        yy6 yy6Var2 = this.d;
                        y21 y21Var = this.h;
                        e84 e84Var3 = (e84) yy6Var2.c;
                        e84Var3.getClass();
                        ab3 ab3Var = (ab3) yy6Var2.d;
                        ab3Var.getClass();
                        i2 = e84Var3.b(ab3Var, y21Var);
                        long L = this.d.L();
                        if (L > this.H.s + j) {
                            this.f.d();
                            vx8 vx8Var2 = this.H;
                            vx8Var2.L.post(vx8Var2.K);
                            j = L;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.L() != -1) {
                    this.h.a = this.d.L();
                }
                gsh.a(this.c);
            } finally {
                if (i2 != 1 && this.d.L() != -1) {
                    this.h.a = this.d.L();
                }
                gsh.a(this.c);
            }
        }
    }

    @Override // xb6
    public final void b() {
        this.n = true;
    }

    public final v63 c(long j, String str) {
        Map map = vx8.o0;
        if (str != null && !str.startsWith("W/")) {
            yq yqVar = new yq(4, (byte) 6);
            yqVar.O(map.entrySet());
            yqVar.N("If-Range", str);
            map = yqVar.h();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.H.r;
        Uri uri = this.b;
        d7i.l(uri, "The uri must be set.");
        return new v63(uri, 1, null, map, j, -1L, str2, 6);
    }
}
