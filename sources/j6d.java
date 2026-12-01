// default package

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class j6d {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public q9f d;
    public z e;
    public t6d f;
    public o6d g;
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

    public j6d(Context context, String str, String str2) {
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
            zVar = new z(this.c, this.b, v6d.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = v6d.d(this.l);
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
                zVar.d = new w5d(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new w5d(null);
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
        p6d.a.execute(new kyc(zVar, this.i, (byte) 3));
    }

    public final void b(int i, String str, long j) {
        z zVar = this.e;
        if (zVar != null) {
            w5d w5dVar = zVar.d;
            boolean z = i == 0;
            synchronized (w5dVar) {
                if (w5dVar.j && z) {
                    w5dVar.h = SystemClock.elapsedRealtime();
                }
                w5dVar.j = false;
                w5dVar.i = false;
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
        t6d t6dVar = zVar.N;
        if (t6dVar == null || (((i = zVar.M) != 0 && Math.abs(t6dVar.d - i) > 1) || !t6dVar.a())) {
            zVar.K = true;
            zVar.c.g(zVar.v);
        }
    }

    public final t6d d() {
        z zVar = this.e;
        t6d t6dVar = zVar == null ? null : zVar.N;
        if (t6dVar != null && (this.f == null || zVar.B)) {
            return t6dVar;
        }
        t6d t6dVar2 = this.f;
        return (t6dVar2 == null || Math.abs(t6dVar2.d - this.i) > 1) ? t6dVar != null ? t6dVar : this.f : this.f;
    }

    public final boolean e() {
        t6d t6dVar;
        z zVar = this.e;
        if (zVar == null || (t6dVar = zVar.N) == null) {
            return false;
        }
        return t6dVar.h || zVar.F;
    }

    public final boolean f() {
        z zVar;
        t6d t6dVar;
        if (this.q == this.p || (zVar = this.e) == null || (t6dVar = zVar.N) == null) {
            return false;
        }
        if (!t6dVar.h && !zVar.F) {
            return false;
        }
        this.q = this.p;
        if (this.d == null) {
            return true;
        }
        d6d.b();
        z5d g = d6d.g(this);
        if (g == null) {
            return true;
        }
        d6d.s(g);
        return true;
    }

    public final void g(String str) {
        if (this.d != null) {
            ae4.d("widget " + this.a + ": " + str);
        }
        o6d o6dVar = this.g;
        if (o6dVar != null) {
            o6dVar.a.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(z zVar) {
        t6d t6dVar;
        z5d g;
        o6d o6dVar;
        if (zVar != this.e || (t6dVar = zVar.N) == null) {
            return;
        }
        if (this.f == null || zVar.B) {
            this.f = null;
            this.j = t6dVar.d;
            boolean z = t6dVar.i;
            Object[] objArr = z != this.k;
            this.k = z;
            int max = Math.max(1, t6dVar.e);
            boolean z2 = max != this.h;
            this.h = max;
            o6d o6dVar2 = this.g;
            if (o6dVar2 != null) {
                n6d n6dVar = o6dVar2.a;
                if (z2) {
                    n6dVar.k();
                }
                n6dVar.i();
            }
            if ((z2 || objArr != false) && this.d != null && (g = d6d.g(this)) != null && this.h > 0) {
                int e = d6d.e(this.j);
                int max2 = Math.max(50, Math.min(600, d6d.e(this.h)));
                boolean z3 = this.k;
                if (e > 0 && g.f == 0 && !g.k && !g.o && d6d.k(g.a()).a(e, max2, z3)) {
                    vi7 a0 = vi7.a0(g.b);
                    a0.a.c(new mg7(a0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                }
                gr9 gr9Var = g.w;
                if (gr9Var != null) {
                    gr9Var.q0("frame off screen");
                }
            }
            if (!f() || z2 || (o6dVar = this.g) == null) {
                return;
            }
            n6d n6dVar2 = o6dVar.a;
            n6dVar2.k();
            n6dVar2.i();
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
        gl.d3(new i6d(this, b));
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
            t6d d = d();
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
                    t6d t6dVar = zVar.O;
                    if (t6dVar != null) {
                        t6dVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    p6d.a.execute(new nva(zVar, j, (byte) 9));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                q9f q9fVar = this.d;
                if (q9fVar != null) {
                    q9fVar.getClass();
                    d6d.F();
                }
            }
        }
    }
}
