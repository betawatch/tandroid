// default package

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class r9g {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public qhf d;
    public z e;
    public aag f;
    public w9g g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public String r;
    public String s;
    public String t;
    public volatile String w;
    public boolean x;
    public boolean y;
    public boolean z;
    public String u = "{}";
    public String v = "{}";
    public boolean l = false;

    public r9g(Context context, String str, String str2) {
        this.c = context.getApplicationContext();
        this.a = str;
        this.b = str2;
    }

    public final void a() {
        z zVar;
        if (this.n || z.a()) {
            return;
        }
        this.n = true;
        z zVar2 = this.e;
        if (zVar2 != null) {
            zVar2.I = true;
            return;
        }
        String str = this.r;
        if (str == null && this.s == null && this.t == null) {
            zVar = new z(this.c, this.b, cag.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = cag.d(this.l);
            }
            zVar = new z(context, str2, str, this.s, this.t);
        }
        String str3 = "{\"data\":" + this.u + ",\"context\":" + this.v + "}";
        boolean z = false;
        if (str3 != null) {
            zVar.j = str3;
            try {
                JSONObject optJSONObject = new JSONObject(str3).optJSONObject("context");
                zVar.e0 = optJSONObject != null && "profile".equals(optJSONObject.optString("surface"));
                zVar.d = new d9g(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new d9g(null);
            }
        }
        zVar.f(this.w);
        zVar.z = this.A;
        zVar.R = this;
        zVar.T = this;
        if (this.m && !this.o) {
            z = true;
        }
        zVar.g(z);
        this.e = zVar;
        this.p++;
        x9g.a.execute(new aaf(zVar, this.i, (byte) 12));
    }

    public final void b(int i, String str, long j) {
        z zVar = this.e;
        if (zVar != null) {
            d9g d9gVar = zVar.d;
            boolean z = i == 0;
            synchronized (d9gVar) {
                if (d9gVar.j && z) {
                    d9gVar.h = SystemClock.elapsedRealtime();
                }
                d9gVar.j = false;
                d9gVar.i = false;
            }
            long j2 = zVar.v;
            if (zVar.A || j2 == 0) {
                return;
            }
            zVar.c.a(j2, j, i, str == null ? null : str.getBytes(StandardCharsets.UTF_8));
        }
    }

    public final void c() {
        int i;
        z zVar = this.e;
        if (zVar == null || zVar.A || zVar.v == 0 || zVar.K) {
            return;
        }
        aag aagVar = zVar.N;
        if (aagVar == null || (((i = zVar.M) != 0 && Math.abs(aagVar.d - i) > 1) || !aagVar.a())) {
            zVar.K = true;
            zVar.c.g(zVar.v);
        }
    }

    public final aag d() {
        z zVar = this.e;
        aag aagVar = zVar == null ? null : zVar.N;
        if (aagVar != null && (this.f == null || zVar.B)) {
            return aagVar;
        }
        aag aagVar2 = this.f;
        return (aagVar2 == null || Math.abs(aagVar2.d - this.i) > 1) ? aagVar != null ? aagVar : this.f : this.f;
    }

    public final boolean e() {
        aag aagVar;
        z zVar = this.e;
        if (zVar == null || (aagVar = zVar.N) == null) {
            return false;
        }
        return aagVar.h || zVar.F;
    }

    public final boolean f() {
        z zVar;
        aag aagVar;
        if (this.q == this.p || (zVar = this.e) == null || (aagVar = zVar.N) == null) {
            return false;
        }
        if (!aagVar.h && !zVar.F) {
            return false;
        }
        this.q = this.p;
        if (this.d == null) {
            return true;
        }
        l9g.b();
        i9g g = l9g.g(this);
        if (g == null) {
            return true;
        }
        l9g.s(g);
        return true;
    }

    public final void g(String str) {
        if (this.d != null) {
            xc4.d("widget " + this.a + ": " + str);
        }
        w9g w9gVar = this.g;
        if (w9gVar != null) {
            w9gVar.a.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(z zVar) {
        aag aagVar;
        i9g g;
        w9g w9gVar;
        if (zVar != this.e || (aagVar = zVar.N) == null) {
            return;
        }
        if (this.f == null || zVar.B) {
            this.f = null;
            this.j = aagVar.d;
            boolean z = aagVar.i;
            Object[] objArr = z != this.k;
            this.k = z;
            int max = Math.max(1, aagVar.e);
            boolean z2 = max != this.h;
            this.h = max;
            w9g w9gVar2 = this.g;
            if (w9gVar2 != null) {
                v9g v9gVar = w9gVar2.a;
                if (z2) {
                    v9gVar.k();
                }
                v9gVar.i();
            }
            if ((z2 || objArr != false) && this.d != null && (g = l9g.g(this)) != null && this.h > 0) {
                int e = l9g.e(this.j);
                int max2 = Math.max(50, Math.min(600, l9g.e(this.h)));
                boolean z3 = this.k;
                if (e > 0 && g.f == 0 && !g.k && !g.o && l9g.k(g.a()).a(e, max2, z3)) {
                    hg7 c0 = hg7.c0(g.b);
                    c0.a.b(new wd7(c0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                }
                yl9 yl9Var = g.w;
                if (yl9Var != null) {
                    yl9Var.q0("frame off screen");
                }
            }
            if (!f() || z2 || (w9gVar = this.g) == null) {
                return;
            }
            v9g v9gVar2 = w9gVar.a;
            v9gVar2.k();
            v9gVar2.i();
        }
    }

    public final void i(String str) {
        if (str == null || str.equals(this.u)) {
            return;
        }
        this.u = str;
        z zVar = this.e;
        if (zVar != null) {
            long j = zVar.v;
            if (zVar.A || j == 0) {
                return;
            }
            zVar.c.c(j, str.getBytes(StandardCharsets.UTF_8));
        }
    }

    public final synchronized void j(float f, float f2, boolean z) {
        byte b = 0;
        boolean z2 = f > 0.0f;
        if (!z) {
            if (this.x && z2 == this.y) {
                return;
            }
        }
        this.x = z;
        this.y = z2;
        String format = String.format(Locale.US, "{\"top\":0,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":%.2f}", Float.valueOf(f), Float.valueOf(f2));
        if (format.equals(this.w)) {
            return;
        }
        this.w = format;
        pm.h3(new q9g(this, b));
    }

    public final void k(String str) {
        if (str == null || str.equals(this.r)) {
            return;
        }
        this.r = str;
        this.l = str.contains("\"dark\"");
        z zVar = this.e;
        if (zVar == null || zVar.A || str == null || str.equals(zVar.H)) {
            return;
        }
        zVar.H = str;
        str.contains("\"dark\"");
        long j = zVar.v;
        if (j != 0) {
            zVar.c.i(j, str.getBytes(StandardCharsets.UTF_8));
        }
    }

    public final void l(boolean z) {
        this.m = z;
        z zVar = this.e;
        if (zVar != null) {
            zVar.g(z && !this.o);
        }
    }

    public final void m(int i) {
        if (i <= 0 || i == this.i) {
            return;
        }
        this.i = i;
        z zVar = this.e;
        if (zVar == null || i <= 0 || i == zVar.M || zVar.A) {
            return;
        }
        zVar.M = i;
        long j = zVar.v;
        if (j != 0) {
            zVar.c.m(j, i / zVar.l);
        }
    }

    public final void n() {
        this.n = false;
        if (this.e != null) {
            aag d = d();
            if (d != null) {
                this.f = d;
            }
            z zVar = this.e;
            if (!zVar.A) {
                zVar.A = true;
                zVar.R = null;
                zVar.a.removeCallbacks(zVar.W);
                zVar.a.removeCallbacks(zVar.V);
                zVar.a.removeCallbacks(zVar.X);
                zVar.a.removeCallbacks(zVar.b0);
                if (zVar.J) {
                    Choreographer.getInstance().removeFrameCallback(zVar.Y);
                }
                zVar.J = false;
                synchronized (zVar.s) {
                    aag aagVar = zVar.O;
                    if (aagVar != null) {
                        aagVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    x9g.a.execute(new po9(zVar, j, (byte) 13));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                qhf qhfVar = this.d;
                if (qhfVar != null) {
                    qhfVar.getClass();
                    l9g.E();
                }
            }
        }
    }
}
