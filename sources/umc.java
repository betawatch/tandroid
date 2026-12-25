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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class umc {
    public int A;
    public boolean B;
    public final Context a;
    public final bw2 b;
    public final boolean c;
    public final ma7 d;
    public final m3a e;
    public final a0c f;
    public final long g;
    public final HandlerThread h;
    public final a0c i;
    public final ArrayList j;
    public final Object k;
    public final qqa l;
    public final ArrayList m;
    public final nx7 n;
    public final lw2 o;
    public final Object p;
    public final Object q;
    public final z50 r;
    public final Object s;
    public final zp9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public umc(Context context, bw2 bw2Var, mmc mmcVar, twf twfVar, wj3 wj3Var, rg3 rg3Var, zp9 zp9Var, nx7 nx7Var, m3a m3aVar, pq2 pq2Var, a0c a0cVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = bw2Var;
        this.d = new ma7((Object) rg3Var, (byte) 16);
        this.t = zp9Var;
        this.e = m3aVar;
        this.f = a0cVar;
        this.g = j;
        this.n = nx7Var;
        this.u = z;
        StringBuilder p = k09.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(swc.a);
        p.append("]");
        b2e.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        qqa qqaVar = new qqa(bw2Var);
        x06 x06Var = bw2Var.b;
        this.l = qqaVar;
        LogSessionId logSessionId2 = logSessionId;
        mf3 mf3Var = new mf3(context, new h73(new zl2(context)), logSessionId2);
        int i = 0;
        while (i < x06Var.size()) {
            tmc tmcVar = new tmc(this, i, bw2Var, mmcVar, twfVar, wj3Var, pq2Var, logSessionId2);
            p14 p14Var = (p14) x06Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = mmcVar.d;
            boolean z2 = bw2Var.f;
            lz lzVar = new lz();
            lzVar.a = i2;
            lzVar.b = z2;
            mf3 mf3Var2 = mf3Var;
            arrayList.add(new wpa(p14Var, mf3Var2, lzVar, tmcVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            mf3Var = mf3Var2;
        }
        this.c = this.x != x06Var.size();
        this.p = new Object();
        this.o = new lw2();
        this.q = new Object();
        this.r = new z50();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new a0c(new Handler(looper, new kv3(this, (byte) 3)));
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
                x9a x9aVar = (x9a) this.m.get(i4);
                if (!x9aVar.d) {
                    gx4 l = x9aVar.l();
                    if (l != null) {
                        if (x9aVar.c != null) {
                            fx4 a = l.a();
                            a.l = x9aVar.c;
                            l = new gx4(a);
                        }
                        if (!x9aVar.a.d(l.t)) {
                            String c = i07.c(l);
                            if (x9aVar.a.d(c)) {
                                fx4 a2 = l.a();
                                a2.s = lt7.n(c);
                                l = new gx4(a2);
                            }
                        }
                        try {
                            x9aVar.a.a(l);
                            x9aVar.d = true;
                        } catch (kx7 e) {
                            throw new ve4("Muxer error", e, 7001, i3);
                        } catch (lx7 e2) {
                            throw new ve4("Muxer error", e2, 7003, i3);
                        }
                    }
                    i = i4;
                    if (x9aVar.m() && x9aVar.n()) {
                        i4 = i;
                        i3 = 0;
                    }
                }
                if (x9aVar.m()) {
                    nx7 nx7Var = x9aVar.a;
                    int i5 = x9aVar.b;
                    if (nx7Var.f && nx7Var.d.indexOfKey(i5) >= 0) {
                        mx7 mx7Var = (mx7) nx7Var.d.get(i5);
                        nx7Var.j = Math.max(0L, Math.min(nx7Var.j, mx7Var.c));
                        nx7Var.k = Math.max(nx7Var.k, mx7Var.f);
                        m3a m3aVar = nx7Var.c;
                        gx4 gx4Var = mx7Var.a;
                        long j = mx7Var.f;
                        if (j > 0) {
                            long j2 = mx7Var.d;
                            if (j2 > 0) {
                                i = i4;
                                long j3 = mx7Var.c;
                                if (j != j3) {
                                    i2 = (int) swc.g0(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    int i6 = mx7Var.e;
                                    we4 we4Var = ((ug3) m3aVar.b).o;
                                    String str = gx4Var.t;
                                    if (i5 == 1) {
                                        we4Var.h = str;
                                        int i7 = gx4Var.N;
                                        tjf.f(i7 > 0 || i7 == -1);
                                        we4Var.e = i7;
                                        int i8 = gx4Var.P;
                                        tjf.f(i8 > 0 || i8 == -2147483647);
                                        we4Var.f = i8;
                                        tjf.f(i2 > 0 || i2 == -2147483647);
                                        we4Var.d = i2;
                                    } else if (i5 == 2) {
                                        we4Var.o = str;
                                        int i9 = gx4Var.A;
                                        tjf.f(i9 > 0 || i9 == -1);
                                        we4Var.l = i9;
                                        int i10 = gx4Var.B;
                                        tjf.f(i10 > 0 || i10 == -1);
                                        we4Var.k = i10;
                                        we4Var.j = gx4Var.L;
                                        tjf.f(i2 > 0 || i2 == -2147483647);
                                        we4Var.i = i2;
                                        tjf.f(i6 >= 0);
                                        we4Var.m = i6;
                                    }
                                    swc.M(i5);
                                    LinkedHashMap linkedHashMap = pe3.a;
                                    synchronized (pe3.class) {
                                    }
                                    if (nx7Var.m != 1) {
                                        nx7Var.d.delete(i5);
                                        if (nx7Var.d.size() == 0) {
                                            nx7Var.g = true;
                                            pe3.c();
                                        }
                                    } else if (i5 == 2) {
                                        nx7Var.n = true;
                                    } else if (i5 == 1) {
                                        nx7Var.o = true;
                                    }
                                    long n0 = swc.n0(nx7Var.k - nx7Var.j);
                                    if (nx7Var.m == 1 && nx7Var.n && (nx7Var.o || nx7Var.s == 1)) {
                                        nx7Var.c.Z(n0);
                                    } else if (nx7Var.g) {
                                        nx7Var.c.Z(n0);
                                    }
                                }
                                i2 = -2147483647;
                                int i62 = mx7Var.e;
                                we4 we4Var2 = ((ug3) m3aVar.b).o;
                                String str2 = gx4Var.t;
                                if (i5 == 1) {
                                }
                                swc.M(i5);
                                LinkedHashMap linkedHashMap2 = pe3.a;
                                synchronized (pe3.class) {
                                }
                            }
                        }
                        i = i4;
                        i2 = -2147483647;
                        int i622 = mx7Var.e;
                        we4 we4Var22 = ((ug3) m3aVar.b).o;
                        String str22 = gx4Var.t;
                        if (i5 == 1) {
                        }
                        swc.M(i5);
                        LinkedHashMap linkedHashMap22 = pe3.a;
                        synchronized (pe3.class) {
                        }
                    }
                    i = i4;
                } else {
                    i = i4;
                    ze3 k = x9aVar.k();
                    if (k != null) {
                        try {
                            nx7 nx7Var2 = x9aVar.a;
                            int i11 = x9aVar.b;
                            ByteBuffer byteBuffer = k.c;
                            byteBuffer.getClass();
                            if (nx7Var2.e(i11, byteBuffer, k.isKeyFrame(), k.e)) {
                                x9aVar.p();
                                i4 = i;
                                i3 = 0;
                            }
                        } catch (kx7 e3) {
                            throw new ve4("Muxer error", e3, 7001, 0);
                        }
                    }
                }
                if (x9aVar.m()) {
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        d();
        nx7 nx7Var3 = this.n;
        if (nx7Var3.g) {
            return;
        }
        if (nx7Var3.m == 1 && nx7Var3.n && (nx7Var3.o || nx7Var3.s == 1)) {
            return;
        }
        this.i.k(3, 10);
    }

    public final void b(int i, ve4 ve4Var) {
        nx7 nx7Var;
        int i2;
        v06 v06Var = new v06(4);
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            wpa wpaVar = (wpa) this.j.get(i3);
            wpaVar.h();
            v06Var.d(wpaVar.i.g());
        }
        boolean z = i == 1;
        boolean z2 = this.B;
        ve4 ve4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            b2e.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + swc.a + "] [" + e67.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((x9a) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (ve4Var2 == null) {
                        ve4Var2 = ve4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((wpa) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (ve4Var2 == null) {
                        ve4Var2 = ve4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                nx7Var = this.n;
            } catch (RuntimeException e3) {
                if (ve4Var2 == null) {
                    ve4 d = ve4.d(e3);
                    this.y = e3;
                    ve4Var2 = d;
                }
            } catch (kx7 e4) {
                if (ve4Var2 == null) {
                    ve4Var2 = new ve4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i == 1) {
                    i2 = 1;
                } else {
                    i2 = 2;
                    if (i != 2) {
                        qac.g(bxb.i(i, "Unexpected end reason "));
                    }
                }
                nx7Var.b(i2);
                a0c a0cVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                a0cVar.f(new ulc(handlerThread, (byte) 1));
            }
            i2 = 0;
            nx7Var.b(i2);
            a0c a0cVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            a0cVar2.f(new ulc(handlerThread2, (byte) 1));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (ve4Var == null) {
            ve4Var = ve4Var2;
        }
        if (ve4Var == null) {
            if (z2) {
                return;
            }
            tjf.q(this.f.a.post(new wbc((Object) this, (Object) v06Var, (byte) 11)));
            return;
        }
        if (z2) {
            b2e.h("TransformerInternal", "Export error after export ended", ve4Var);
        } else {
            tjf.q(this.f.a.post(new gob(this, v06Var, ve4Var, (byte) 19)));
        }
    }

    public final void c(ve4 ve4Var) {
        synchronized (this.s) {
            if (this.B) {
                b2e.h("TransformerInternal", "Export error after export ended", ve4Var);
            } else {
                e();
                this.i.d(ve4Var, 4, 2, 0).b();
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
            ((p14) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((wpa) this.j.get(i3)).b(this.r);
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
        tjf.p("Internal thread is dead.", this.h.isAlive());
    }
}
