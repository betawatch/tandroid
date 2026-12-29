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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l1f {
    public int A;
    public boolean B;
    public final Context a;
    public final ht2 b;
    public final boolean c;
    public final d57 d;
    public final sw9 e;
    public final krb f;
    public final long g;
    public final HandlerThread h;
    public final krb i;
    public final ArrayList j;
    public final Object k;
    public final zzf l;
    public final ArrayList m;
    public final yr7 n;
    public final rt2 o;
    public final Object p;
    public final Object q;
    public final i50 r;
    public final Object s;
    public final gj9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public l1f(Context context, ht2 ht2Var, d1f d1fVar, wki wkiVar, vg3 vg3Var, pd3 pd3Var, gj9 gj9Var, yr7 yr7Var, sw9 sw9Var, vn2 vn2Var, krb krbVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = ht2Var;
        this.d = new d57((Object) pd3Var, (byte) 17);
        this.t = gj9Var;
        this.e = sw9Var;
        this.f = krbVar;
        this.g = j;
        this.n = yr7Var;
        this.u = z;
        StringBuilder p = nu8.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(lbf.a);
        p.append("]");
        tgg.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        zzf zzfVar = new zzf(ht2Var);
        fv5 fv5Var = ht2Var.b;
        this.l = zzfVar;
        LogSessionId logSessionId2 = logSessionId;
        kc3 kc3Var = new kc3(context, new e43(new c57(context, (byte) 22)), logSessionId2);
        int i = 0;
        while (i < fv5Var.size()) {
            k1f k1fVar = new k1f(this, i, ht2Var, d1fVar, wkiVar, vg3Var, vn2Var, logSessionId2);
            ly3 ly3Var = (ly3) fv5Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = d1fVar.d;
            boolean z2 = ht2Var.f;
            uy uyVar = new uy();
            uyVar.a = i2;
            uyVar.b = z2;
            kc3 kc3Var2 = kc3Var;
            arrayList.add(new fia(ly3Var, kc3Var2, uyVar, k1fVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            kc3Var = kc3Var2;
        }
        this.c = this.x != fv5Var.size();
        this.p = new Object();
        this.o = new rt2();
        this.q = new Object();
        this.r = new i50();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new krb(new Handler(looper, new gs3(this, (byte) 3)));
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
                t2a t2aVar = (t2a) this.m.get(i4);
                if (!t2aVar.d) {
                    et4 l = t2aVar.l();
                    if (l != null) {
                        if (t2aVar.c != null) {
                            dt4 a = l.a();
                            a.l = t2aVar.c;
                            l = new et4(a);
                        }
                        if (!t2aVar.a.d(l.t)) {
                            String c = yu6.c(l);
                            if (t2aVar.a.d(c)) {
                                dt4 a2 = l.a();
                                a2.s = xn7.n(c);
                                l = new et4(a2);
                            }
                        }
                        try {
                            t2aVar.a.a(l);
                            t2aVar.d = true;
                        } catch (vr7 e) {
                            throw new cb4("Muxer error", e, 7001, i3);
                        } catch (wr7 e2) {
                            throw new cb4("Muxer error", e2, 7003, i3);
                        }
                    }
                    i = i4;
                    if (t2aVar.m() && t2aVar.n()) {
                        i4 = i;
                        i3 = 0;
                    }
                }
                if (t2aVar.m()) {
                    yr7 yr7Var = t2aVar.a;
                    int i5 = t2aVar.b;
                    if (yr7Var.f && yr7Var.d.indexOfKey(i5) >= 0) {
                        xr7 xr7Var = (xr7) yr7Var.d.get(i5);
                        yr7Var.j = Math.max(0L, Math.min(yr7Var.j, xr7Var.c));
                        yr7Var.k = Math.max(yr7Var.k, xr7Var.f);
                        sw9 sw9Var = yr7Var.c;
                        et4 et4Var = xr7Var.a;
                        long j = xr7Var.f;
                        if (j > 0) {
                            long j2 = xr7Var.d;
                            if (j2 > 0) {
                                i = i4;
                                long j3 = xr7Var.c;
                                if (j != j3) {
                                    i2 = (int) lbf.g0(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    int i6 = xr7Var.e;
                                    db4 db4Var = ((sd3) sw9Var.b).o;
                                    String str = et4Var.t;
                                    if (i5 == 1) {
                                        db4Var.h = str;
                                        int i7 = et4Var.N;
                                        wyh.f(i7 > 0 || i7 == -1);
                                        db4Var.e = i7;
                                        int i8 = et4Var.P;
                                        wyh.f(i8 > 0 || i8 == -2147483647);
                                        db4Var.f = i8;
                                        wyh.f(i2 > 0 || i2 == -2147483647);
                                        db4Var.d = i2;
                                    } else if (i5 == 2) {
                                        db4Var.o = str;
                                        int i9 = et4Var.A;
                                        wyh.f(i9 > 0 || i9 == -1);
                                        db4Var.l = i9;
                                        int i10 = et4Var.B;
                                        wyh.f(i10 > 0 || i10 == -1);
                                        db4Var.k = i10;
                                        db4Var.j = et4Var.L;
                                        wyh.f(i2 > 0 || i2 == -2147483647);
                                        db4Var.i = i2;
                                        wyh.f(i6 >= 0);
                                        db4Var.m = i6;
                                    }
                                    lbf.M(i5);
                                    LinkedHashMap linkedHashMap = nb3.a;
                                    synchronized (nb3.class) {
                                    }
                                    if (yr7Var.m != 1) {
                                        yr7Var.d.delete(i5);
                                        if (yr7Var.d.size() == 0) {
                                            yr7Var.g = true;
                                            nb3.c();
                                        }
                                    } else if (i5 == 2) {
                                        yr7Var.n = true;
                                    } else if (i5 == 1) {
                                        yr7Var.o = true;
                                    }
                                    long n0 = lbf.n0(yr7Var.k - yr7Var.j);
                                    if (yr7Var.m == 1 && yr7Var.n && (yr7Var.o || yr7Var.s == 1)) {
                                        yr7Var.c.O0(n0);
                                    } else if (yr7Var.g) {
                                        yr7Var.c.O0(n0);
                                    }
                                }
                                i2 = -2147483647;
                                int i62 = xr7Var.e;
                                db4 db4Var2 = ((sd3) sw9Var.b).o;
                                String str2 = et4Var.t;
                                if (i5 == 1) {
                                }
                                lbf.M(i5);
                                LinkedHashMap linkedHashMap2 = nb3.a;
                                synchronized (nb3.class) {
                                }
                            }
                        }
                        i = i4;
                        i2 = -2147483647;
                        int i622 = xr7Var.e;
                        db4 db4Var22 = ((sd3) sw9Var.b).o;
                        String str22 = et4Var.t;
                        if (i5 == 1) {
                        }
                        lbf.M(i5);
                        LinkedHashMap linkedHashMap22 = nb3.a;
                        synchronized (nb3.class) {
                        }
                    }
                    i = i4;
                } else {
                    i = i4;
                    xb3 k = t2aVar.k();
                    if (k != null) {
                        try {
                            yr7 yr7Var2 = t2aVar.a;
                            int i11 = t2aVar.b;
                            ByteBuffer byteBuffer = k.c;
                            byteBuffer.getClass();
                            if (yr7Var2.e(i11, byteBuffer, k.isKeyFrame(), k.e)) {
                                t2aVar.p();
                                i4 = i;
                                i3 = 0;
                            }
                        } catch (vr7 e3) {
                            throw new cb4("Muxer error", e3, 7001, 0);
                        }
                    }
                }
                if (t2aVar.m()) {
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        d();
        yr7 yr7Var3 = this.n;
        if (yr7Var3.g) {
            return;
        }
        if (yr7Var3.m == 1 && yr7Var3.n && (yr7Var3.o || yr7Var3.s == 1)) {
            return;
        }
        this.i.k(3, 10);
    }

    public final void b(int i, cb4 cb4Var) {
        yr7 yr7Var;
        byte b = 4;
        dv5 dv5Var = new dv5(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            fia fiaVar = (fia) this.j.get(i2);
            fiaVar.h();
            dv5Var.d(fiaVar.i.g());
        }
        int i3 = 1;
        boolean z = i == 1;
        boolean z2 = this.B;
        cb4 cb4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            tgg.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + lbf.a + "] [" + v07.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((t2a) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (cb4Var2 == null) {
                        cb4Var2 = cb4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((fia) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (cb4Var2 == null) {
                        cb4Var2 = cb4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                yr7Var = this.n;
            } catch (RuntimeException e3) {
                if (cb4Var2 == null) {
                    cb4 d = cb4.d(e3);
                    this.y = e3;
                    cb4Var2 = d;
                }
            } catch (vr7 e4) {
                if (cb4Var2 == null) {
                    cb4Var2 = new cb4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        rfe.b(mob.j(i, "Unexpected end reason "));
                    }
                }
                yr7Var.b(i3);
                krb krbVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                krbVar.f(new axe(handlerThread, b));
            }
            i3 = 0;
            yr7Var.b(i3);
            krb krbVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            krbVar2.f(new axe(handlerThread2, b));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (cb4Var == null) {
            cb4Var = cb4Var2;
        }
        if (cb4Var == null) {
            if (z2) {
                return;
            }
            wyh.q(this.f.a.post(new lne((Object) this, (Object) dv5Var, (byte) 15)));
            return;
        }
        if (z2) {
            tgg.h("TransformerInternal", "Export error after export ended", cb4Var);
        } else {
            wyh.q(this.f.a.post(new bfb((Object) this, (Object) dv5Var, (Object) cb4Var, (byte) 21)));
        }
    }

    public final void c(cb4 cb4Var) {
        synchronized (this.s) {
            if (this.B) {
                tgg.h("TransformerInternal", "Export error after export ended", cb4Var);
            } else {
                e();
                this.i.d(cb4Var, 4, 2, 0).b();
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
            ((ly3) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((fia) this.j.get(i3)).b(this.r);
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
        wyh.p("Internal thread is dead.", this.h.isAlive());
    }
}
