// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import j$.util.Objects;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g7e {
    public int A;
    public boolean B;
    public final Context a;
    public final vv2 b;
    public final boolean c;
    public final ta7 d;
    public final kb5 e;
    public final a1c f;
    public final long g;
    public final HandlerThread h;
    public final a1c i;
    public final ArrayList j;
    public final Object k;
    public final t5f l;
    public final ArrayList m;
    public final xx7 n;
    public final fw2 o;
    public final Object p;
    public final Object q;
    public final x50 r;
    public final Object s;
    public final tq9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public g7e(Context context, vv2 vv2Var, y6e y6eVar, ihh ihhVar, pj3 pj3Var, lg3 lg3Var, tq9 tq9Var, xx7 xx7Var, kb5 kb5Var, jq2 jq2Var, a1c a1cVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = vv2Var;
        this.d = new ta7((Object) lg3Var, (byte) 16);
        this.t = tq9Var;
        this.e = kb5Var;
        this.f = a1cVar;
        this.g = j;
        this.n = xx7Var;
        this.u = z;
        StringBuilder p = g19.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(ghe.a);
        p.append("]");
        rmf.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        t5f t5fVar = new t5f(vv2Var);
        t06 t06Var = vv2Var.b;
        this.l = t5fVar;
        LogSessionId logSessionId2 = logSessionId;
        gf3 gf3Var = new gf3(context, new om0(new sl2(context)), logSessionId2);
        int i = 0;
        while (i < t06Var.size()) {
            f7e f7eVar = new f7e(this, i, vv2Var, y6eVar, ihhVar, pj3Var, jq2Var, logSessionId2);
            m14 m14Var = (m14) t06Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = y6eVar.d;
            boolean z2 = vv2Var.f;
            jz jzVar = new jz();
            jzVar.a = i2;
            jzVar.b = z2;
            gf3 gf3Var2 = gf3Var;
            arrayList.add(new oqa(m14Var, gf3Var2, jzVar, f7eVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            gf3Var = gf3Var2;
        }
        this.c = this.x != t06Var.size();
        this.p = new Object();
        this.o = new fw2();
        this.q = new Object();
        this.r = new x50();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new a1c(new Handler(looper, new gv3(this, (byte) 3)));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0157 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.m.size()) {
            while (true) {
                paa paaVar = (paa) this.m.get(i4);
                if (!paaVar.d) {
                    cx4 l = paaVar.l();
                    if (l != null) {
                        if (paaVar.c != null) {
                            bx4 a = l.a();
                            a.l = paaVar.c;
                            l = new cx4(a);
                        }
                        if (!paaVar.a.d(l.t)) {
                            String c = p07.c(l);
                            if (paaVar.a.d(c)) {
                                bx4 a2 = l.a();
                                a2.s = vt7.n(c);
                                l = new cx4(a2);
                            }
                        }
                        try {
                            paaVar.a.a(l);
                            paaVar.d = true;
                        } catch (ux7 e) {
                            throw new qe4("Muxer error", e, 7001, i3);
                        } catch (vx7 e2) {
                            throw new qe4("Muxer error", e2, 7003, i3);
                        }
                    }
                    i = i4;
                    if (paaVar.m() && paaVar.n()) {
                        i4 = i;
                        i3 = 0;
                    }
                }
                if (paaVar.m()) {
                    xx7 xx7Var = paaVar.a;
                    int i5 = paaVar.b;
                    if (xx7Var.f && xx7Var.d.indexOfKey(i5) >= 0) {
                        wx7 wx7Var = (wx7) xx7Var.d.get(i5);
                        xx7Var.j = Math.max(0L, Math.min(xx7Var.j, wx7Var.c));
                        xx7Var.k = Math.max(xx7Var.k, wx7Var.f);
                        kb5 kb5Var = xx7Var.c;
                        cx4 cx4Var = wx7Var.a;
                        long j = wx7Var.f;
                        if (j > 0) {
                            long j2 = wx7Var.d;
                            if (j2 > 0) {
                                i = i4;
                                long j3 = wx7Var.c;
                                if (j != j3) {
                                    i2 = (int) ghe.g0(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    int i6 = wx7Var.e;
                                    re4 re4Var = ((og3) kb5Var.a).o;
                                    String str = cx4Var.t;
                                    if (i5 == 1) {
                                        re4Var.h = str;
                                        int i7 = cx4Var.N;
                                        i4h.f(i7 > 0 || i7 == -1);
                                        re4Var.e = i7;
                                        int i8 = cx4Var.P;
                                        i4h.f(i8 > 0 || i8 == -2147483647);
                                        re4Var.f = i8;
                                        i4h.f(i2 > 0 || i2 == -2147483647);
                                        re4Var.d = i2;
                                    } else if (i5 == 2) {
                                        re4Var.o = str;
                                        int i9 = cx4Var.A;
                                        i4h.f(i9 > 0 || i9 == -1);
                                        re4Var.l = i9;
                                        int i10 = cx4Var.B;
                                        i4h.f(i10 > 0 || i10 == -1);
                                        re4Var.k = i10;
                                        re4Var.j = cx4Var.L;
                                        i4h.f(i2 > 0 || i2 == -2147483647);
                                        re4Var.i = i2;
                                        i4h.f(i6 >= 0);
                                        re4Var.m = i6;
                                    }
                                    ghe.M(i5);
                                    LinkedHashMap linkedHashMap = je3.a;
                                    synchronized (je3.class) {
                                    }
                                    if (xx7Var.m != 1) {
                                        xx7Var.d.delete(i5);
                                        if (xx7Var.d.size() == 0) {
                                            xx7Var.g = true;
                                            je3.c();
                                        }
                                    } else if (i5 == 2) {
                                        xx7Var.n = true;
                                    } else if (i5 == 1) {
                                        xx7Var.o = true;
                                    }
                                    long n0 = ghe.n0(xx7Var.k - xx7Var.j);
                                    if (xx7Var.m == 1 && xx7Var.n && (xx7Var.o || xx7Var.s == 1)) {
                                        xx7Var.c.S0(n0);
                                    } else if (xx7Var.g) {
                                        xx7Var.c.S0(n0);
                                    }
                                }
                                i2 = -2147483647;
                                int i62 = wx7Var.e;
                                re4 re4Var2 = ((og3) kb5Var.a).o;
                                String str2 = cx4Var.t;
                                if (i5 == 1) {
                                }
                                ghe.M(i5);
                                LinkedHashMap linkedHashMap2 = je3.a;
                                synchronized (je3.class) {
                                }
                            }
                        }
                        i = i4;
                        i2 = -2147483647;
                        int i622 = wx7Var.e;
                        re4 re4Var22 = ((og3) kb5Var.a).o;
                        String str22 = cx4Var.t;
                        if (i5 == 1) {
                        }
                        ghe.M(i5);
                        LinkedHashMap linkedHashMap22 = je3.a;
                        synchronized (je3.class) {
                        }
                    }
                    i = i4;
                } else {
                    i = i4;
                    te3 k = paaVar.k();
                    if (k != null) {
                        try {
                            xx7 xx7Var2 = paaVar.a;
                            int i11 = paaVar.b;
                            ByteBuffer byteBuffer = k.c;
                            byteBuffer.getClass();
                            if (xx7Var2.e(i11, byteBuffer, k.isKeyFrame(), k.e)) {
                                paaVar.p();
                                i4 = i;
                                i3 = 0;
                            }
                        } catch (ux7 e3) {
                            throw new qe4("Muxer error", e3, 7001, 0);
                        }
                    }
                }
                if (paaVar.m()) {
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        d();
        xx7 xx7Var3 = this.n;
        if (xx7Var3.g) {
            return;
        }
        if (xx7Var3.m == 1 && xx7Var3.n && (xx7Var3.o || xx7Var3.s == 1)) {
            return;
        }
        this.i.k(3, 10);
    }

    public final void b(int i, qe4 qe4Var) {
        xx7 xx7Var;
        r06 r06Var = new r06(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            oqa oqaVar = (oqa) this.j.get(i2);
            oqaVar.h();
            r06Var.d(oqaVar.i.g());
        }
        int i3 = 1;
        boolean z = i == 1;
        boolean z2 = this.B;
        qe4 qe4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            rmf.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ghe.a + "] [" + m67.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((paa) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (qe4Var2 == null) {
                        qe4Var2 = qe4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((oqa) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (qe4Var2 == null) {
                        qe4Var2 = qe4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                xx7Var = this.n;
            } catch (RuntimeException e3) {
                if (qe4Var2 == null) {
                    qe4 d = qe4.d(e3);
                    this.y = e3;
                    qe4Var2 = d;
                }
            } catch (ux7 e4) {
                if (qe4Var2 == null) {
                    qe4Var2 = new qe4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        dld.b(ayb.i(i, "Unexpected end reason "));
                    }
                }
                xx7Var.b(i3);
                a1c a1cVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                a1cVar.f(new oub(handlerThread, (byte) 29));
            }
            i3 = 0;
            xx7Var.b(i3);
            a1c a1cVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            a1cVar2.f(new oub(handlerThread2, (byte) 29));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (qe4Var == null) {
            qe4Var = qe4Var2;
        }
        if (qe4Var == null) {
            if (z2) {
                return;
            }
            i4h.q(this.f.a.post(new rud((Object) this, (Object) r06Var, (byte) 13)));
            return;
        }
        if (z2) {
            rmf.h("TransformerInternal", "Export error after export ended", qe4Var);
        } else {
            i4h.q(this.f.a.post(new yob((Object) this, (Object) r06Var, (Object) qe4Var, (byte) 20)));
        }
    }

    public final void c(qe4 qe4Var) {
        synchronized (this.s) {
            if (this.B) {
                rmf.h("TransformerInternal", "Export error after export ended", qe4Var);
            } else {
                e();
                this.i.d(qe4Var, 4, 2, 0).b();
            }
        }
    }

    public final void d() {
        if (this.B) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((m14) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((oqa) this.j.get(i3)).b(this.r);
            if (b != 2) {
                synchronized (this.q) {
                    this.z = b;
                    this.A = 0;
                }
                return;
            }
            i += this.r.a;
            i2++;
        }
        synchronized (this.q) {
            this.z = 2;
            this.A = i / i2;
        }
    }

    public final void e() {
        i4h.p("Internal thread is dead.", this.h.isAlive());
    }
}
