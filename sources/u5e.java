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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u5e {
    public int A;
    public boolean B;
    public final Context a;
    public final uv2 b;
    public final boolean c;
    public final fa7 d;
    public final jb5 e;
    public final tzb f;
    public final long g;
    public final HandlerThread h;
    public final tzb i;
    public final ArrayList j;
    public final Object k;
    public final e4f l;
    public final ArrayList m;
    public final jx7 n;
    public final ew2 o;
    public final Object p;
    public final Object q;
    public final x50 r;
    public final Object s;
    public final up9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public u5e(Context context, uv2 uv2Var, m5e m5eVar, tfh tfhVar, oj3 oj3Var, kg3 kg3Var, up9 up9Var, jx7 jx7Var, jb5 jb5Var, iq2 iq2Var, tzb tzbVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = uv2Var;
        this.d = new fa7((Object) kg3Var, (byte) 16);
        this.t = up9Var;
        this.e = jb5Var;
        this.f = tzbVar;
        this.g = j;
        this.n = jx7Var;
        this.u = z;
        StringBuilder p = g09.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(ufe.a);
        p.append("]");
        flf.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        e4f e4fVar = new e4f(uv2Var);
        r06 r06Var = uv2Var.b;
        this.l = e4fVar;
        LogSessionId logSessionId2 = logSessionId;
        ff3 ff3Var = new ff3(context, new om0(new rl2(context)), logSessionId2);
        int i = 0;
        while (i < r06Var.size()) {
            t5e t5eVar = new t5e(this, i, uv2Var, m5eVar, tfhVar, oj3Var, iq2Var, logSessionId2);
            l14 l14Var = (l14) r06Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = m5eVar.d;
            boolean z2 = uv2Var.f;
            jz jzVar = new jz();
            jzVar.a = i2;
            jzVar.b = z2;
            ff3 ff3Var2 = ff3Var;
            arrayList.add(new ppa(l14Var, ff3Var2, jzVar, t5eVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            ff3Var = ff3Var2;
        }
        this.c = this.x != r06Var.size();
        this.p = new Object();
        this.o = new ew2();
        this.q = new Object();
        this.r = new x50();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new tzb(new Handler(looper, new fv3(this, (byte) 3)));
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
                q9a q9aVar = (q9a) this.m.get(i4);
                if (!q9aVar.d) {
                    bx4 l = q9aVar.l();
                    if (l != null) {
                        if (q9aVar.c != null) {
                            ax4 a = l.a();
                            a.l = q9aVar.c;
                            l = new bx4(a);
                        }
                        if (!q9aVar.a.d(l.t)) {
                            String c = b07.c(l);
                            if (q9aVar.a.d(c)) {
                                ax4 a2 = l.a();
                                a2.s = ht7.n(c);
                                l = new bx4(a2);
                            }
                        }
                        try {
                            q9aVar.a.a(l);
                            q9aVar.d = true;
                        } catch (gx7 e) {
                            throw new pe4("Muxer error", e, 7001, i3);
                        } catch (hx7 e2) {
                            throw new pe4("Muxer error", e2, 7003, i3);
                        }
                    }
                    i = i4;
                    if (q9aVar.m() && q9aVar.n()) {
                        i4 = i;
                        i3 = 0;
                    }
                }
                if (q9aVar.m()) {
                    jx7 jx7Var = q9aVar.a;
                    int i5 = q9aVar.b;
                    if (jx7Var.f && jx7Var.d.indexOfKey(i5) >= 0) {
                        ix7 ix7Var = (ix7) jx7Var.d.get(i5);
                        jx7Var.j = Math.max(0L, Math.min(jx7Var.j, ix7Var.c));
                        jx7Var.k = Math.max(jx7Var.k, ix7Var.f);
                        jb5 jb5Var = jx7Var.c;
                        bx4 bx4Var = ix7Var.a;
                        long j = ix7Var.f;
                        if (j > 0) {
                            long j2 = ix7Var.d;
                            if (j2 > 0) {
                                i = i4;
                                long j3 = ix7Var.c;
                                if (j != j3) {
                                    i2 = (int) ufe.g0(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    int i6 = ix7Var.e;
                                    qe4 qe4Var = ((ng3) jb5Var.a).o;
                                    String str = bx4Var.t;
                                    if (i5 == 1) {
                                        qe4Var.h = str;
                                        int i7 = bx4Var.N;
                                        v2h.f(i7 > 0 || i7 == -1);
                                        qe4Var.e = i7;
                                        int i8 = bx4Var.P;
                                        v2h.f(i8 > 0 || i8 == -2147483647);
                                        qe4Var.f = i8;
                                        v2h.f(i2 > 0 || i2 == -2147483647);
                                        qe4Var.d = i2;
                                    } else if (i5 == 2) {
                                        qe4Var.o = str;
                                        int i9 = bx4Var.A;
                                        v2h.f(i9 > 0 || i9 == -1);
                                        qe4Var.l = i9;
                                        int i10 = bx4Var.B;
                                        v2h.f(i10 > 0 || i10 == -1);
                                        qe4Var.k = i10;
                                        qe4Var.j = bx4Var.L;
                                        v2h.f(i2 > 0 || i2 == -2147483647);
                                        qe4Var.i = i2;
                                        v2h.f(i6 >= 0);
                                        qe4Var.m = i6;
                                    }
                                    ufe.M(i5);
                                    LinkedHashMap linkedHashMap = ie3.a;
                                    synchronized (ie3.class) {
                                    }
                                    if (jx7Var.m != 1) {
                                        jx7Var.d.delete(i5);
                                        if (jx7Var.d.size() == 0) {
                                            jx7Var.g = true;
                                            ie3.c();
                                        }
                                    } else if (i5 == 2) {
                                        jx7Var.n = true;
                                    } else if (i5 == 1) {
                                        jx7Var.o = true;
                                    }
                                    long n0 = ufe.n0(jx7Var.k - jx7Var.j);
                                    if (jx7Var.m == 1 && jx7Var.n && (jx7Var.o || jx7Var.s == 1)) {
                                        jx7Var.c.S0(n0);
                                    } else if (jx7Var.g) {
                                        jx7Var.c.S0(n0);
                                    }
                                }
                                i2 = -2147483647;
                                int i62 = ix7Var.e;
                                qe4 qe4Var2 = ((ng3) jb5Var.a).o;
                                String str2 = bx4Var.t;
                                if (i5 == 1) {
                                }
                                ufe.M(i5);
                                LinkedHashMap linkedHashMap2 = ie3.a;
                                synchronized (ie3.class) {
                                }
                            }
                        }
                        i = i4;
                        i2 = -2147483647;
                        int i622 = ix7Var.e;
                        qe4 qe4Var22 = ((ng3) jb5Var.a).o;
                        String str22 = bx4Var.t;
                        if (i5 == 1) {
                        }
                        ufe.M(i5);
                        LinkedHashMap linkedHashMap22 = ie3.a;
                        synchronized (ie3.class) {
                        }
                    }
                    i = i4;
                } else {
                    i = i4;
                    se3 k = q9aVar.k();
                    if (k != null) {
                        try {
                            jx7 jx7Var2 = q9aVar.a;
                            int i11 = q9aVar.b;
                            ByteBuffer byteBuffer = k.c;
                            byteBuffer.getClass();
                            if (jx7Var2.e(i11, byteBuffer, k.isKeyFrame(), k.e)) {
                                q9aVar.p();
                                i4 = i;
                                i3 = 0;
                            }
                        } catch (gx7 e3) {
                            throw new pe4("Muxer error", e3, 7001, 0);
                        }
                    }
                }
                if (q9aVar.m()) {
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        d();
        jx7 jx7Var3 = this.n;
        if (jx7Var3.g) {
            return;
        }
        if (jx7Var3.m == 1 && jx7Var3.n && (jx7Var3.o || jx7Var3.s == 1)) {
            return;
        }
        this.i.k(3, 10);
    }

    public final void b(int i, pe4 pe4Var) {
        jx7 jx7Var;
        p06 p06Var = new p06(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            ppa ppaVar = (ppa) this.j.get(i2);
            ppaVar.h();
            p06Var.d(ppaVar.i.g());
        }
        int i3 = 1;
        boolean z = i == 1;
        boolean z2 = this.B;
        pe4 pe4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            flf.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ufe.a + "] [" + y57.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((q9a) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (pe4Var2 == null) {
                        pe4Var2 = pe4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((ppa) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (pe4Var2 == null) {
                        pe4Var2 = pe4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                jx7Var = this.n;
            } catch (gx7 e3) {
                if (pe4Var2 == null) {
                    pe4Var2 = new pe4("Muxer error", e3, 7001, 0);
                }
            } catch (RuntimeException e4) {
                if (pe4Var2 == null) {
                    pe4 d = pe4.d(e4);
                    this.y = e4;
                    pe4Var2 = d;
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        ujd.b(uwb.i(i, "Unexpected end reason "));
                    }
                }
                jx7Var.b(i3);
                tzb tzbVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                tzbVar.f(new ptb(handlerThread, (byte) 29));
            }
            i3 = 0;
            jx7Var.b(i3);
            tzb tzbVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            tzbVar2.f(new ptb(handlerThread2, (byte) 29));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (pe4Var == null) {
            pe4Var = pe4Var2;
        }
        if (pe4Var == null) {
            if (z2) {
                return;
            }
            v2h.q(this.f.a.post(new vvd((Object) this, (Object) p06Var, (byte) 10)));
            return;
        }
        if (z2) {
            flf.h("TransformerInternal", "Export error after export ended", pe4Var);
        } else {
            v2h.q(this.f.a.post(new znb(this, p06Var, pe4Var, (byte) 19)));
        }
    }

    public final void c(pe4 pe4Var) {
        synchronized (this.s) {
            if (this.B) {
                flf.h("TransformerInternal", "Export error after export ended", pe4Var);
            } else {
                e();
                this.i.d(pe4Var, 4, 2, 0).b();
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
            ((l14) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((ppa) this.j.get(i3)).b(this.r);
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
        v2h.p("Internal thread is dead.", this.h.isAlive());
    }
}
