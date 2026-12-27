package org.telegram.utils.twidget;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class z {
    public static boolean g0;
    public volatile boolean A;
    public volatile boolean B;
    public volatile long C;
    public volatile long D;
    public volatile boolean E;
    public volatile boolean F;
    public volatile boolean G;
    public String H;
    public boolean I;
    public boolean J;
    public boolean K;
    public volatile boolean L;
    public int M;
    public v6f N;
    public v6f O;
    public JSONObject P;
    public boolean Q;
    public m6f R;
    public float[] S;
    public m6f T;
    public String U;
    public long Z;
    public boolean a0;
    public long c0;
    public final Context e;
    public volatile boolean e0;
    public final String f;
    public boolean f0;
    public final boolean g;
    public final String h;
    public final String i;
    public volatile String k;
    public final float l;
    public volatile int t;
    public volatile boolean u;
    public volatile long v;
    public volatile float x;
    public volatile long z;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final WidgetSandboxBackend b = new WidgetSandboxBackend(this);
    public final b c = x.w;
    public volatile x5f d = new x5f(null);
    public volatile String j = "{}";
    public final long m = System.nanoTime();
    public final AtomicBoolean n = new AtomicBoolean();
    public final AtomicBoolean o = new AtomicBoolean();
    public final AtomicBoolean p = new AtomicBoolean();
    public final AtomicBoolean q = new AtomicBoolean();
    public final AtomicBoolean r = new AtomicBoolean();
    public final Object s = new Object();
    public final HashMap w = new HashMap();
    public final AtomicBoolean y = new AtomicBoolean();
    public final t6f V = new t6f(this, 0);
    public final t6f W = new t6f(this, 1);
    public final t6f X = new t6f(this, 2);
    public final w12 Y = new w12(this, (byte) 5);
    public final t6f b0 = new t6f(this, 3);
    public final t6f d0 = new t6f(this, 4);

    public z(Context context, String str, String str2, String str3, String str4) {
        this.e = context.getApplicationContext();
        this.f = str;
        this.H = str2;
        str2.contains("\"dark\"");
        this.g = true;
        this.h = str3 == null ? "en-US" : str3;
        this.i = str4 == null ? "{}" : str4;
        this.l = context.getResources().getDisplayMetrics().density;
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (aee.h(i).o() && wp7.w1(i).r4.I0.f) {
                return true;
            }
        }
        return false;
    }

    public static void d(Context context) {
        ActivityManager activityManager;
        if (a() || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || activityManager.isLowRamDevice()) {
            return;
        }
        tt ttVar = tt.f;
        if (ttVar == null || ttVar.a > 0) {
            try {
                x xVar = x.w;
                synchronized (xVar.a) {
                    if (xVar.j == null) {
                        xVar.j = context.getApplicationContext();
                    }
                    xVar.k = true;
                    xVar.l = true;
                    xVar.b.removeCallbacks(xVar.v);
                    xVar.w();
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        if (g0 || ttVar == null) {
            return;
        }
        g0 = true;
        ttVar.d.add(new u6f(context));
    }

    public final void b(boolean z) {
        this.a.post(new hj8((byte) 26, (Object) this, z));
    }

    public final void c(w5f w5fVar, w6f[] w6fVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, c7f c7fVar) {
        Object obj;
        boolean z = this.E;
        if (this.D == 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (this.C == 0) {
                this.C = uptimeMillis;
            }
            if (z) {
                this.D = uptimeMillis;
            }
        }
        Object obj2 = this.s;
        synchronized (obj2) {
            try {
                try {
                    if (this.A) {
                        w5fVar.b();
                        return;
                    }
                    v6f v6fVar = this.O;
                    if (v6fVar != null) {
                        v6fVar.a.b();
                    }
                    try {
                        this.O = new v6f(w5fVar, w6fVarArr, d, i, i2, f, f2, i3, i4, i5, c7fVar, z, this.G);
                        if (!this.Q) {
                            this.Q = true;
                            this.a.post(this.V);
                        }
                        this.t = i2;
                        this.u = true;
                    } catch (Throwable th) {
                        th = th;
                        obj = obj2;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    public final void e() {
        if (this.A || this.v == 0 || this.J || this.o.get()) {
            return;
        }
        if (!this.n.get()) {
            if (!this.L) {
                return;
            }
            if (!this.p.get() && !this.q.get() && !this.r.get()) {
                return;
            }
        }
        this.J = true;
        Choreographer.getInstance().postFrameCallback(this.Y);
    }

    public final void f(String str) {
        if (this.A || str == null || str.equals(this.k)) {
            return;
        }
        this.k = str;
        long j = this.v;
        if (j != 0) {
            this.c.h(j, str.getBytes(StandardCharsets.UTF_8));
        }
    }

    public final void g(boolean z) {
        if (this.A || this.L == z) {
            return;
        }
        this.L = z;
        if (z) {
            this.Z = SystemClock.uptimeMillis();
        }
        long j = this.v;
        if (j != 0) {
            this.c.l(j, z);
        }
        if (z) {
            e();
        }
    }

    public final void h(int i) {
        long j;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ujd.b("Start WidgetSandboxSession off UI");
            return;
        }
        if (a()) {
            ujd.b("Widgets are disabled by the app config");
            return;
        }
        if (this.M == 0) {
            this.M = i;
        }
        SystemClock.uptimeMillis();
        Trace.beginSection("WidgetSandbox:Create");
        try {
            try {
                if (!this.A) {
                    String str = this.k;
                    String str2 = this.j;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        JSONObject jSONObject2 = new JSONObject(str2);
                        if (jSONObject.has("content")) {
                            jSONObject2.put("contentSafeArea", jSONObject.optJSONObject("content"));
                            jSONObject2.put("safeArea", jSONObject.optJSONObject("device"));
                            jSONObject2.put("viewportHeight", jSONObject.optDouble("viewportHeight", 0.0d));
                        } else {
                            jSONObject2.put("contentSafeArea", jSONObject);
                        }
                        str2 = jSONObject2.toString();
                    }
                    b bVar = this.c;
                    Context context = this.e;
                    String str3 = this.f;
                    String str4 = this.H;
                    float f = this.l;
                    j = bVar.b(context, str3, str4, i / f, f, this.g ? 1 : 0, this.h, this.i, str2, oo6.M0(2131742213, null), this.L, this.b);
                    try {
                        SystemClock.uptimeMillis();
                        this.a.post(new k10((Object) this, j, i, (Object) this.H, (Object) str, (byte) 14));
                    } catch (Exception e) {
                        e = e;
                        if (j != 0) {
                            s6f.a.execute(new f6a(this, j, (byte) 12));
                        }
                        this.a.post(new h3f(this, e, (byte) 14));
                        throw e;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                j = 0;
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void i(int i, float f, float f2, int i2, boolean z, boolean z2, int i3, int i4) {
        if (i == 0 && this.L) {
            x5f x5fVar = this.d;
            synchronized (x5fVar) {
                x5fVar.d++;
                x5fVar.f = SystemClock.elapsedRealtime();
            }
        }
        long j = this.v;
        if (this.A || j == 0) {
            return;
        }
        this.c.k(j, i, f, f2, i2, z, z2, i3, i4);
    }
}
