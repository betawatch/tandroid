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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class coc {
    public int A;
    public boolean B;
    public final Context a;
    public final dw2 b;
    public final boolean c;
    public final bb7 d;
    public final n4a e;
    public final h1c f;
    public final long g;
    public final HandlerThread h;
    public final h1c i;
    public final ArrayList j;
    public final Object k;
    public final qra l;
    public final ArrayList m;
    public final by7 n;
    public final nw2 o;
    public final Object p;
    public final Object q;
    public final z50 r;
    public final Object s;
    public final zq9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public coc(Context context, dw2 dw2Var, unc uncVar, cyf cyfVar, yj3 yj3Var, tg3 tg3Var, zq9 zq9Var, by7 by7Var, n4a n4aVar, rq2 rq2Var, h1c h1cVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = dw2Var;
        this.d = new bb7((Object) tg3Var, (byte) 16);
        this.t = zq9Var;
        this.e = n4aVar;
        this.f = h1cVar;
        this.g = j;
        this.n = by7Var;
        this.u = z;
        StringBuilder p = j19.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(ayc.a);
        p.append("]");
        j3e.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        qra qraVar = new qra(dw2Var);
        b16 b16Var = dw2Var.b;
        this.l = qraVar;
        LogSessionId logSessionId2 = logSessionId;
        of3 of3Var = new of3(context, new j73(new bm2(context)), logSessionId2);
        int i = 0;
        while (i < b16Var.size()) {
            boc bocVar = new boc(this, i, dw2Var, uncVar, cyfVar, yj3Var, rq2Var, logSessionId2);
            r14 r14Var = (r14) b16Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = uncVar.d;
            boolean z2 = dw2Var.f;
            lz lzVar = new lz();
            lzVar.a = i2;
            lzVar.b = z2;
            of3 of3Var2 = of3Var;
            arrayList.add(new wqa(r14Var, of3Var2, lzVar, bocVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            of3Var = of3Var2;
        }
        this.c = this.x != b16Var.size();
        this.p = new Object();
        this.o = new nw2();
        this.q = new Object();
        this.r = new z50();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new h1c(new Handler(looper, new mv3(this, (byte) 3)));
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
                xaa xaaVar = (xaa) this.m.get(i4);
                if (!xaaVar.d) {
                    ix4 l = xaaVar.l();
                    if (l != null) {
                        if (xaaVar.c != null) {
                            hx4 a = l.a();
                            a.l = xaaVar.c;
                            l = new ix4(a);
                        }
                        if (!xaaVar.a.d(l.t)) {
                            String c = x07.c(l);
                            if (xaaVar.a.d(c)) {
                                hx4 a2 = l.a();
                                a2.s = zt7.n(c);
                                l = new ix4(a2);
                            }
                        }
                        try {
                            xaaVar.a.a(l);
                            xaaVar.d = true;
                        } catch (yx7 e) {
                            throw new xe4("Muxer error", e, 7001, i3);
                        } catch (zx7 e2) {
                            throw new xe4("Muxer error", e2, 7003, i3);
                        }
                    }
                    i = i4;
                    if (xaaVar.m() && xaaVar.n()) {
                        i4 = i;
                        i3 = 0;
                    }
                }
                if (xaaVar.m()) {
                    by7 by7Var = xaaVar.a;
                    int i5 = xaaVar.b;
                    if (by7Var.f && by7Var.d.indexOfKey(i5) >= 0) {
                        ay7 ay7Var = (ay7) by7Var.d.get(i5);
                        by7Var.j = Math.max(0L, Math.min(by7Var.j, ay7Var.c));
                        by7Var.k = Math.max(by7Var.k, ay7Var.f);
                        n4a n4aVar = by7Var.c;
                        ix4 ix4Var = ay7Var.a;
                        long j = ay7Var.f;
                        if (j > 0) {
                            long j2 = ay7Var.d;
                            if (j2 > 0) {
                                i = i4;
                                long j3 = ay7Var.c;
                                if (j != j3) {
                                    i2 = (int) ayc.g0(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    int i6 = ay7Var.e;
                                    ye4 ye4Var = ((wg3) n4aVar.b).o;
                                    String str = ix4Var.t;
                                    if (i5 == 1) {
                                        ye4Var.h = str;
                                        int i7 = ix4Var.N;
                                        alf.f(i7 > 0 || i7 == -1);
                                        ye4Var.e = i7;
                                        int i8 = ix4Var.P;
                                        alf.f(i8 > 0 || i8 == -2147483647);
                                        ye4Var.f = i8;
                                        alf.f(i2 > 0 || i2 == -2147483647);
                                        ye4Var.d = i2;
                                    } else if (i5 == 2) {
                                        ye4Var.o = str;
                                        int i9 = ix4Var.A;
                                        alf.f(i9 > 0 || i9 == -1);
                                        ye4Var.l = i9;
                                        int i10 = ix4Var.B;
                                        alf.f(i10 > 0 || i10 == -1);
                                        ye4Var.k = i10;
                                        ye4Var.j = ix4Var.L;
                                        alf.f(i2 > 0 || i2 == -2147483647);
                                        ye4Var.i = i2;
                                        alf.f(i6 >= 0);
                                        ye4Var.m = i6;
                                    }
                                    ayc.M(i5);
                                    LinkedHashMap linkedHashMap = re3.a;
                                    synchronized (re3.class) {
                                    }
                                    if (by7Var.m != 1) {
                                        by7Var.d.delete(i5);
                                        if (by7Var.d.size() == 0) {
                                            by7Var.g = true;
                                            re3.c();
                                        }
                                    } else if (i5 == 2) {
                                        by7Var.n = true;
                                    } else if (i5 == 1) {
                                        by7Var.o = true;
                                    }
                                    long n0 = ayc.n0(by7Var.k - by7Var.j);
                                    if (by7Var.m == 1 && by7Var.n && (by7Var.o || by7Var.s == 1)) {
                                        by7Var.c.Z(n0);
                                    } else if (by7Var.g) {
                                        by7Var.c.Z(n0);
                                    }
                                }
                                i2 = -2147483647;
                                int i62 = ay7Var.e;
                                ye4 ye4Var2 = ((wg3) n4aVar.b).o;
                                String str2 = ix4Var.t;
                                if (i5 == 1) {
                                }
                                ayc.M(i5);
                                LinkedHashMap linkedHashMap2 = re3.a;
                                synchronized (re3.class) {
                                }
                            }
                        }
                        i = i4;
                        i2 = -2147483647;
                        int i622 = ay7Var.e;
                        ye4 ye4Var22 = ((wg3) n4aVar.b).o;
                        String str22 = ix4Var.t;
                        if (i5 == 1) {
                        }
                        ayc.M(i5);
                        LinkedHashMap linkedHashMap22 = re3.a;
                        synchronized (re3.class) {
                        }
                    }
                    i = i4;
                } else {
                    i = i4;
                    bf3 k = xaaVar.k();
                    if (k != null) {
                        try {
                            by7 by7Var2 = xaaVar.a;
                            int i11 = xaaVar.b;
                            ByteBuffer byteBuffer = k.c;
                            byteBuffer.getClass();
                            if (by7Var2.e(i11, byteBuffer, k.isKeyFrame(), k.e)) {
                                xaaVar.p();
                                i4 = i;
                                i3 = 0;
                            }
                        } catch (yx7 e3) {
                            throw new xe4("Muxer error", e3, 7001, 0);
                        }
                    }
                }
                if (xaaVar.m()) {
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        d();
        by7 by7Var3 = this.n;
        if (by7Var3.g) {
            return;
        }
        if (by7Var3.m == 1 && by7Var3.n && (by7Var3.o || by7Var3.s == 1)) {
            return;
        }
        this.i.k(3, 10);
    }

    public final void b(int i, xe4 xe4Var) {
        by7 by7Var;
        z06 z06Var = new z06(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            wqa wqaVar = (wqa) this.j.get(i2);
            wqaVar.h();
            z06Var.d(wqaVar.i.g());
        }
        int i3 = 1;
        boolean z = i == 1;
        boolean z2 = this.B;
        xe4 xe4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            j3e.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ayc.a + "] [" + t67.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((xaa) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (xe4Var2 == null) {
                        xe4Var2 = xe4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((wqa) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (xe4Var2 == null) {
                        xe4Var2 = xe4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                by7Var = this.n;
            } catch (RuntimeException e3) {
                if (xe4Var2 == null) {
                    xe4 d = xe4.d(e3);
                    this.y = e3;
                    xe4Var2 = d;
                }
            } catch (yx7 e4) {
                if (xe4Var2 == null) {
                    xe4Var2 = new xe4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        w5c.h(dg9.m(i, "Unexpected end reason "));
                    }
                }
                by7Var.b(i3);
                h1c h1cVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                h1cVar.f(new vub(handlerThread, (byte) 29));
            }
            i3 = 0;
            by7Var.b(i3);
            h1c h1cVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            h1cVar2.f(new vub(handlerThread2, (byte) 29));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (xe4Var == null) {
            xe4Var = xe4Var2;
        }
        if (xe4Var == null) {
            if (z2) {
                return;
            }
            alf.q(this.f.a.post(new y9c((Object) this, (Object) z06Var, (byte) 15)));
            return;
        }
        if (z2) {
            j3e.h("TransformerInternal", "Export error after export ended", xe4Var);
        } else {
            alf.q(this.f.a.post(new fpb((Object) this, (Object) z06Var, (Object) xe4Var, (byte) 20)));
        }
    }

    public final void c(xe4 xe4Var) {
        synchronized (this.s) {
            if (this.B) {
                j3e.h("TransformerInternal", "Export error after export ended", xe4Var);
            } else {
                e();
                this.i.d(xe4Var, 4, 2, 0).b();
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
            ((r14) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((wqa) this.j.get(i3)).b(this.r);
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
        alf.p("Internal thread is dead.", this.h.isAlive());
    }
}
