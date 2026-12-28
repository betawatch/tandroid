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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class iye {
    public int A;
    public boolean B;
    public final Context a;
    public final gt2 b;
    public final boolean c;
    public final w37 d;
    public final yu9 e;
    public final cpb f;
    public final long g;
    public final HandlerThread h;
    public final cpb i;
    public final ArrayList j;
    public final Object k;
    public final ewf l;
    public final ArrayList m;
    public final tq7 n;
    public final qt2 o;
    public final Object p;
    public final Object q;
    public final i50 r;
    public final Object s;
    public final oh9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public iye(Context context, gt2 gt2Var, aye ayeVar, chi chiVar, ug3 ug3Var, od3 od3Var, oh9 oh9Var, tq7 tq7Var, yu9 yu9Var, un2 un2Var, cpb cpbVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = gt2Var;
        this.d = new w37((Object) od3Var, (byte) 17);
        this.t = oh9Var;
        this.e = yu9Var;
        this.f = cpbVar;
        this.g = j;
        this.n = tq7Var;
        this.u = z;
        StringBuilder p = vs8.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(t7f.a);
        p.append("]");
        cdg.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        ewf ewfVar = new ewf(gt2Var);
        dv5 dv5Var = gt2Var.b;
        this.l = ewfVar;
        LogSessionId logSessionId2 = logSessionId;
        jc3 jc3Var = new jc3(context, new d43(new v37(context, (byte) 22)), logSessionId2);
        int i = 0;
        while (i < dv5Var.size()) {
            hye hyeVar = new hye(this, i, gt2Var, ayeVar, chiVar, ug3Var, un2Var, logSessionId2);
            ky3 ky3Var = (ky3) dv5Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = ayeVar.d;
            boolean z2 = gt2Var.f;
            uy uyVar = new uy();
            uyVar.a = i2;
            uyVar.b = z2;
            jc3 jc3Var2 = jc3Var;
            arrayList.add(new lga(ky3Var, jc3Var2, uyVar, hyeVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            jc3Var = jc3Var2;
        }
        this.c = this.x != dv5Var.size();
        this.p = new Object();
        this.o = new qt2();
        this.q = new Object();
        this.r = new i50();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new cpb(new Handler(looper, new fs3(this, (byte) 3)));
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
                a1a a1aVar = (a1a) this.m.get(i4);
                if (!a1aVar.d) {
                    dt4 l = a1aVar.l();
                    if (l != null) {
                        if (a1aVar.c != null) {
                            ct4 a = l.a();
                            a.l = a1aVar.c;
                            l = new dt4(a);
                        }
                        if (!a1aVar.a.d(l.t)) {
                            String c = rt6.c(l);
                            if (a1aVar.a.d(c)) {
                                ct4 a2 = l.a();
                                a2.s = sm7.n(c);
                                l = new dt4(a2);
                            }
                        }
                        try {
                            a1aVar.a.a(l);
                            a1aVar.d = true;
                        } catch (qq7 e) {
                            throw new bb4("Muxer error", e, 7001, i3);
                        } catch (rq7 e2) {
                            throw new bb4("Muxer error", e2, 7003, i3);
                        }
                    }
                    i = i4;
                    if (a1aVar.m() && a1aVar.n()) {
                        i4 = i;
                        i3 = 0;
                    }
                }
                if (a1aVar.m()) {
                    tq7 tq7Var = a1aVar.a;
                    int i5 = a1aVar.b;
                    if (tq7Var.f && tq7Var.d.indexOfKey(i5) >= 0) {
                        sq7 sq7Var = (sq7) tq7Var.d.get(i5);
                        tq7Var.j = Math.max(0L, Math.min(tq7Var.j, sq7Var.c));
                        tq7Var.k = Math.max(tq7Var.k, sq7Var.f);
                        yu9 yu9Var = tq7Var.c;
                        dt4 dt4Var = sq7Var.a;
                        long j = sq7Var.f;
                        if (j > 0) {
                            long j2 = sq7Var.d;
                            if (j2 > 0) {
                                i = i4;
                                long j3 = sq7Var.c;
                                if (j != j3) {
                                    i2 = (int) t7f.g0(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    int i6 = sq7Var.e;
                                    cb4 cb4Var = ((rd3) yu9Var.b).o;
                                    String str = dt4Var.t;
                                    if (i5 == 1) {
                                        cb4Var.h = str;
                                        int i7 = dt4Var.N;
                                        evh.f(i7 > 0 || i7 == -1);
                                        cb4Var.e = i7;
                                        int i8 = dt4Var.P;
                                        evh.f(i8 > 0 || i8 == -2147483647);
                                        cb4Var.f = i8;
                                        evh.f(i2 > 0 || i2 == -2147483647);
                                        cb4Var.d = i2;
                                    } else if (i5 == 2) {
                                        cb4Var.o = str;
                                        int i9 = dt4Var.A;
                                        evh.f(i9 > 0 || i9 == -1);
                                        cb4Var.l = i9;
                                        int i10 = dt4Var.B;
                                        evh.f(i10 > 0 || i10 == -1);
                                        cb4Var.k = i10;
                                        cb4Var.j = dt4Var.L;
                                        evh.f(i2 > 0 || i2 == -2147483647);
                                        cb4Var.i = i2;
                                        evh.f(i6 >= 0);
                                        cb4Var.m = i6;
                                    }
                                    t7f.M(i5);
                                    LinkedHashMap linkedHashMap = mb3.a;
                                    synchronized (mb3.class) {
                                    }
                                    if (tq7Var.m != 1) {
                                        tq7Var.d.delete(i5);
                                        if (tq7Var.d.size() == 0) {
                                            tq7Var.g = true;
                                            mb3.c();
                                        }
                                    } else if (i5 == 2) {
                                        tq7Var.n = true;
                                    } else if (i5 == 1) {
                                        tq7Var.o = true;
                                    }
                                    long n0 = t7f.n0(tq7Var.k - tq7Var.j);
                                    if (tq7Var.m == 1 && tq7Var.n && (tq7Var.o || tq7Var.s == 1)) {
                                        tq7Var.c.O0(n0);
                                    } else if (tq7Var.g) {
                                        tq7Var.c.O0(n0);
                                    }
                                }
                                i2 = -2147483647;
                                int i62 = sq7Var.e;
                                cb4 cb4Var2 = ((rd3) yu9Var.b).o;
                                String str2 = dt4Var.t;
                                if (i5 == 1) {
                                }
                                t7f.M(i5);
                                LinkedHashMap linkedHashMap2 = mb3.a;
                                synchronized (mb3.class) {
                                }
                            }
                        }
                        i = i4;
                        i2 = -2147483647;
                        int i622 = sq7Var.e;
                        cb4 cb4Var22 = ((rd3) yu9Var.b).o;
                        String str22 = dt4Var.t;
                        if (i5 == 1) {
                        }
                        t7f.M(i5);
                        LinkedHashMap linkedHashMap22 = mb3.a;
                        synchronized (mb3.class) {
                        }
                    }
                    i = i4;
                } else {
                    i = i4;
                    wb3 k = a1aVar.k();
                    if (k != null) {
                        try {
                            tq7 tq7Var2 = a1aVar.a;
                            int i11 = a1aVar.b;
                            ByteBuffer byteBuffer = k.c;
                            byteBuffer.getClass();
                            if (tq7Var2.e(i11, byteBuffer, k.isKeyFrame(), k.e)) {
                                a1aVar.p();
                                i4 = i;
                                i3 = 0;
                            }
                        } catch (qq7 e3) {
                            throw new bb4("Muxer error", e3, 7001, 0);
                        }
                    }
                }
                if (a1aVar.m()) {
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        d();
        tq7 tq7Var3 = this.n;
        if (tq7Var3.g) {
            return;
        }
        if (tq7Var3.m == 1 && tq7Var3.n && (tq7Var3.o || tq7Var3.s == 1)) {
            return;
        }
        this.i.k(3, 10);
    }

    public final void b(int i, bb4 bb4Var) {
        tq7 tq7Var;
        bv5 bv5Var = new bv5(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            lga lgaVar = (lga) this.j.get(i2);
            lgaVar.h();
            bv5Var.d(lgaVar.i.g());
        }
        int i3 = 1;
        boolean z = i == 1;
        boolean z2 = this.B;
        bb4 bb4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            cdg.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + t7f.a + "] [" + oz6.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((a1a) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (bb4Var2 == null) {
                        bb4Var2 = bb4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((lga) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (bb4Var2 == null) {
                        bb4Var2 = bb4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                tq7Var = this.n;
            } catch (RuntimeException e3) {
                if (bb4Var2 == null) {
                    bb4 d = bb4.d(e3);
                    this.y = e3;
                    bb4Var2 = d;
                }
            } catch (qq7 e4) {
                if (bb4Var2 == null) {
                    bb4Var2 = new bb4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        i3 = 2;
                    } else {
                        vce.b(emb.j(i, "Unexpected end reason "));
                    }
                }
                tq7Var.b(i3);
                cpb cpbVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                cpbVar.f(new dwe(handlerThread, (byte) 2));
            }
            i3 = 0;
            tq7Var.b(i3);
            cpb cpbVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            cpbVar2.f(new dwe(handlerThread2, (byte) 2));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (bb4Var == null) {
            bb4Var = bb4Var2;
        }
        if (bb4Var == null) {
            if (z2) {
                return;
            }
            evh.q(this.f.a.post(new joe((Object) this, (Object) bv5Var, (byte) 10)));
            return;
        }
        if (z2) {
            cdg.h("TransformerInternal", "Export error after export ended", bb4Var);
        } else {
            evh.q(this.f.a.post(new pdb(this, bv5Var, bb4Var, (byte) 19)));
        }
    }

    public final void c(bb4 bb4Var) {
        synchronized (this.s) {
            if (this.B) {
                cdg.h("TransformerInternal", "Export error after export ended", bb4Var);
            } else {
                e();
                this.i.d(bb4Var, 4, 2, 0).b();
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
            ((ky3) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((lga) this.j.get(i3)).b(this.r);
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
        evh.p("Internal thread is dead.", this.h.isAlive());
    }
}
