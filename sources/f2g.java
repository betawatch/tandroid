// default package

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class f2g {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public v1g d;
    public z e;
    public o2g f;
    public k2g g;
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

    public f2g(Context context, String str, String str2) {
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
            zVar = new z(this.c, this.b, q2g.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = q2g.d(this.l);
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
                zVar.d = new r1g(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new r1g(null);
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
        l2g.a.execute(new o1f(zVar, this.i, (byte) 12));
    }

    public final void b(int i, String str, long j) {
        z zVar = this.e;
        if (zVar != null) {
            r1g r1gVar = zVar.d;
            boolean z = i == 0;
            synchronized (r1gVar) {
                if (r1gVar.j && z) {
                    r1gVar.h = SystemClock.elapsedRealtime();
                }
                r1gVar.j = false;
                r1gVar.i = false;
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
        o2g o2gVar = zVar.N;
        if (o2gVar == null || (((i = zVar.M) != 0 && Math.abs(o2gVar.d - i) > 1) || !o2gVar.a())) {
            zVar.K = true;
            zVar.c.g(zVar.v);
        }
    }

    public final o2g d() {
        z zVar = this.e;
        o2g o2gVar = zVar == null ? null : zVar.N;
        if (o2gVar != null && (this.f == null || zVar.B)) {
            return o2gVar;
        }
        o2g o2gVar2 = this.f;
        return (o2gVar2 == null || Math.abs(o2gVar2.d - this.i) > 1) ? o2gVar != null ? o2gVar : this.f : this.f;
    }

    public final boolean e() {
        o2g o2gVar;
        z zVar = this.e;
        if (zVar == null || (o2gVar = zVar.N) == null) {
            return false;
        }
        return o2gVar.h || zVar.F;
    }

    public final boolean f() {
        z zVar;
        o2g o2gVar;
        if (this.q == this.p || (zVar = this.e) == null || (o2gVar = zVar.N) == null) {
            return false;
        }
        if (!o2gVar.h && !zVar.F) {
            return false;
        }
        this.q = this.p;
        if (this.d == null) {
            return true;
        }
        z1g.b();
        w1g g = z1g.g(this);
        if (g == null) {
            return true;
        }
        z1g.s(g);
        return true;
    }

    public final void g(String str) {
        if (this.d != null) {
            ug4.d("widget " + this.a + ": " + str);
        }
        k2g k2gVar = this.g;
        if (k2gVar != null) {
            k2gVar.a.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(z zVar) {
        o2g o2gVar;
        w1g g;
        k2g k2gVar;
        if (zVar != this.e || (o2gVar = zVar.N) == null) {
            return;
        }
        if (this.f == null || zVar.B) {
            this.f = null;
            this.j = o2gVar.d;
            boolean z = o2gVar.i;
            Object[] objArr = z != this.k;
            this.k = z;
            int max = Math.max(1, o2gVar.e);
            boolean z2 = max != this.h;
            this.h = max;
            k2g k2gVar2 = this.g;
            if (k2gVar2 != null) {
                j2g j2gVar = k2gVar2.a;
                if (z2) {
                    j2gVar.h();
                }
                j2gVar.d();
            }
            if ((z2 || objArr != false) && this.d != null && (g = z1g.g(this)) != null && this.h > 0) {
                int e = z1g.e(this.j);
                int max2 = Math.max(50, Math.min(600, z1g.e(this.h)));
                boolean z3 = this.k;
                if (e > 0 && g.f == 0 && !g.k && !g.o && z1g.k(g.a()).a(e, max2, z3)) {
                    cn7 c0 = cn7.c0(g.b);
                    c0.a.b(new sk7(c0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                }
                ew9 ew9Var = g.w;
                if (ew9Var != null) {
                    ew9Var.q0("frame off screen");
                }
            }
            if (!f() || z2 || (k2gVar = this.g) == null) {
                return;
            }
            j2g j2gVar2 = k2gVar.a;
            j2gVar2.h();
            j2gVar2.d();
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
        nm.h3(new e2g(this, b));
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
            o2g d = d();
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
                    o2g o2gVar = zVar.O;
                    if (o2gVar != null) {
                        o2gVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    l2g.a.execute(new xy9(zVar, j, (byte) 13));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                v1g v1gVar = this.d;
                if (v1gVar != null) {
                    v1gVar.getClass();
                    z1g.E();
                }
            }
        }
    }
}
