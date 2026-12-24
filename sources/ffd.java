// default package

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ffd {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public kif d;
    public z e;
    public pfd f;
    public kfd g;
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

    public ffd(Context context, String str, String str2) {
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
            zVar = new z(this.c, this.b, rfd.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = rfd.d(this.l);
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
                zVar.d = new sed(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new sed(null);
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
        lfd.a.execute(new tpc(zVar, this.i, (byte) 9));
    }

    public final void b(int i, String str, long j) {
        z zVar = this.e;
        if (zVar != null) {
            sed sedVar = zVar.d;
            boolean z = i == 0;
            synchronized (sedVar) {
                if (sedVar.j && z) {
                    sedVar.h = SystemClock.elapsedRealtime();
                }
                sedVar.j = false;
                sedVar.i = false;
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
        pfd pfdVar = zVar.N;
        if (pfdVar == null || (((i = zVar.M) != 0 && Math.abs(pfdVar.d - i) > 1) || !pfdVar.a())) {
            zVar.K = true;
            zVar.c.g(zVar.v);
        }
    }

    public final pfd d() {
        z zVar = this.e;
        pfd pfdVar = zVar == null ? null : zVar.N;
        if (pfdVar != null && (this.f == null || zVar.B)) {
            return pfdVar;
        }
        pfd pfdVar2 = this.f;
        return (pfdVar2 == null || Math.abs(pfdVar2.d - this.i) > 1) ? pfdVar != null ? pfdVar : this.f : this.f;
    }

    public final boolean e() {
        pfd pfdVar;
        z zVar = this.e;
        if (zVar == null || (pfdVar = zVar.N) == null) {
            return false;
        }
        return pfdVar.h || zVar.F;
    }

    public final boolean f() {
        z zVar;
        pfd pfdVar;
        if (this.q == this.p || (zVar = this.e) == null || (pfdVar = zVar.N) == null) {
            return false;
        }
        if (!pfdVar.h && !zVar.F) {
            return false;
        }
        this.q = this.p;
        if (this.d == null) {
            return true;
        }
        zed.b();
        wed g = zed.g(this);
        if (g == null) {
            return true;
        }
        zed.s(g);
        return true;
    }

    public final void g(String str) {
        if (this.d != null) {
            zf4.d("widget " + this.a + ": " + str);
        }
        kfd kfdVar = this.g;
        if (kfdVar != null) {
            kfdVar.a.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(z zVar) {
        pfd pfdVar;
        wed g;
        kfd kfdVar;
        if (zVar != this.e || (pfdVar = zVar.N) == null) {
            return;
        }
        if (this.f == null || zVar.B) {
            this.f = null;
            this.j = pfdVar.d;
            boolean z = pfdVar.i;
            Object[] objArr = z != this.k;
            this.k = z;
            int max = Math.max(1, pfdVar.e);
            boolean z2 = max != this.h;
            this.h = max;
            kfd kfdVar2 = this.g;
            if (kfdVar2 != null) {
                jfd jfdVar = kfdVar2.a;
                if (z2) {
                    jfdVar.j();
                }
                jfdVar.i();
            }
            if ((z2 || objArr != false) && this.d != null && (g = zed.g(this)) != null && this.h > 0) {
                int e = zed.e(this.j);
                int max2 = Math.max(50, Math.min(600, zed.e(this.h)));
                boolean z3 = this.k;
                if (e > 0 && g.f == 0 && !g.k && !g.o && zed.k(g.a()).a(e, max2, z3)) {
                    en7 a0 = en7.a0(g.b);
                    a0.a.b(new vk7(a0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                }
                hx9 hx9Var = g.w;
                if (hx9Var != null) {
                    hx9Var.q0("frame off screen");
                }
            }
            if (!f() || z2 || (kfdVar = this.g) == null) {
                return;
            }
            jfd jfdVar2 = kfdVar.a;
            jfdVar2.j();
            jfdVar2.i();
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
        bm.g3(new efd(this, b));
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
            pfd d = d();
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
                    pfd pfdVar = zVar.O;
                    if (pfdVar != null) {
                        pfdVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    lfd.a.execute(new fr9(zVar, j, (byte) 11));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                kif kifVar = this.d;
                if (kifVar != null) {
                    kifVar.getClass();
                    zed.E();
                }
            }
        }
    }
}
