// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class r9f {
    public static final short u;
    public final Context a;
    public final n9f b;
    public final wd9 c;
    public final boolean d;
    public final short e;
    public final pb6 f;
    public final hsi g;
    public final ef3 h;
    public final ac3 i;
    public final dig j;
    public final Looper k;
    public final zjb l;
    public final w6b m = new w6b((Object) this, (byte) 6);
    public final ml0 n;
    public dc3 o;
    public rr2 p;
    public rr2 q;
    public String r;
    public xw3 s;
    public r29 t;

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    static {
        xw6.a("media3.transformer");
        u = (int) (pjf.S() ? 25000L : 10000L);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public r9f(Context context, n9f n9fVar, wd9 wd9Var, boolean z, long j, pb6 pb6Var, hsi hsiVar, ef3 ef3Var, ac3 ac3Var, dig digVar, Looper looper, ml0 ml0Var) {
        this.a = context;
        this.b = n9fVar;
        this.c = wd9Var;
        this.d = z;
        this.e = (int) j;
        this.f = pb6Var;
        this.g = hsiVar;
        this.h = ef3Var;
        this.i = ac3Var;
        this.j = digVar;
        this.k = looper;
        this.n = ml0Var;
        this.l = new zjb(new Handler(looper, null));
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 35 && this.d;
    }

    public final void b() {
        Looper myLooper;
        Looper myLooper2 = Looper.myLooper();
        Looper looper = this.k;
        if (myLooper2 != looper) {
            une.b("Transformer is accessed on the wrong thread.");
            return;
        }
        dc3 dc3Var = this.o;
        if (dc3Var == null) {
            c();
            return;
        }
        try {
            dc3Var.a();
            if (myLooper == looper) {
                return;
            }
        } finally {
            d50 d50Var = new d50();
            if (Looper.myLooper() == looper) {
                dc3 dc3Var2 = this.o;
                r3 = dc3Var2 != null ? dc3Var2.b(d50Var) : 0;
                if (a()) {
                    r5 = r3 == 2 ? d50Var.a : -1;
                    if (this.s == null) {
                        d();
                    }
                    xw3 xw3Var = this.s;
                    xw3Var.getClass();
                    xw3Var.e(r5);
                }
                this.o = null;
                c();
            }
            une.b("Transformer is accessed on the wrong thread.");
        }
        une.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        r29 r29Var = this.t;
        if (r29Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) r29Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) r29Var.b).shutdownNow();
            this.t = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LogSessionId d() {
        boolean z;
        rr2 rr2Var;
        if (!a()) {
            return null;
        }
        ml0 ml0Var = this.n;
        ml0Var.getClass();
        ww3 ww3Var = new ww3(ml0Var.a);
        LogSessionId a = ww3Var.a();
        String str = ld3.b;
        rr2 rr2Var2 = this.p;
        rr2Var2.getClass();
        boolean z2 = true;
        if (rr2Var2.d.a.isEmpty()) {
            rr2 rr2Var3 = this.p;
            rr2Var3.getClass();
            if (!m1i.a(rr2Var3.b, new x10((byte) 6))) {
                z = false;
                rr2Var = this.p;
                rr2Var.getClass();
                if (rr2Var.d.b.isEmpty()) {
                    rr2 rr2Var4 = this.p;
                    rr2Var4.getClass();
                    if (!m1i.a(rr2Var4.b, new x10((byte) 7))) {
                        z2 = false;
                    }
                }
                this.s = new xw3(ww3Var, str, z, z2);
                return a;
            }
        }
        z = true;
        rr2Var = this.p;
        rr2Var.getClass();
        if (rr2Var.d.b.isEmpty()) {
        }
        this.s = new xw3(ww3Var, str, z, z2);
        return a;
    }

    public final void e(tw3 tw3Var, String str) {
        uw3 uw3Var;
        zjb zjbVar = this.l;
        hs5 hs5Var = uw3.e;
        oj3 oj3Var = new oj3((byte) 2);
        ((tr5) oj3Var.b).c(tw3Var);
        uw3 uw3Var2 = new uw3(oj3Var);
        tr5 tr5Var = new tr5(4);
        tr5Var.c(uw3Var2);
        tr5Var.f(new uw3[0]);
        wd9 g = tr5Var.g();
        rr2 rr2Var = new rr2();
        a7i.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        rr2Var.b = vr5.q(g);
        rr2Var.c = rfi.d;
        rr2Var.d = ax3.c;
        rr2 a = rr2Var.a();
        if (Looper.myLooper() != this.k) {
            une.b("Transformer is accessed on the wrong thread.");
            return;
        }
        a7i.p("There is already an export in progress.", this.o == null);
        long j = this.e;
        if (j != -9223372036854775807L) {
            i9b i9bVar = new i9b((Object) this, (byte) 13);
            r29 r29Var = new r29(j, i9bVar);
            this.t = r29Var;
            r29Var.d = ((ScheduledExecutorService) r29Var.b).schedule(new b5g(i9bVar, (byte) 1), r29Var.a, TimeUnit.MILLISECONDS);
        }
        this.q = a;
        ArrayList arrayList = new ArrayList();
        mp4 listIterator = a.b.listIterator(0);
        while (listIterator.hasNext()) {
            uw3 uw3Var3 = (uw3) listIterator.next();
            ArrayList arrayList2 = new ArrayList();
            mp4 listIterator2 = uw3Var3.a.listIterator(0);
            while (listIterator2.hasNext()) {
                tw3 tw3Var2 = (tw3) listIterator2.next();
                a7i.q(tw3Var2.h.isEmpty());
                sw3 a2 = tw3Var2.a();
                a2.h = vr5.q(vr5.u(new e0f((byte) 1)));
                arrayList2.add(new tw3(a2));
            }
            a7i.f(!arrayList2.isEmpty());
            hs5 hs5Var2 = uw3Var3.b;
            if (hs5Var2.contains(-2)) {
                oj3 oj3Var2 = new oj3(arrayList2);
                boolean z = uw3Var3.c;
                a7i.q(((hs5) oj3Var2.c).contains(-2));
                if (z) {
                    gs5 gs5Var = new gs5(4);
                    gs5Var.g((hs5) oj3Var2.c);
                    gs5Var.f(1);
                    oj3Var2.c = gs5Var.h();
                } else {
                    hs5 hs5Var3 = (hs5) oj3Var2.c;
                    int i = hs5.c;
                    vpa vpaVar = new vpa(1);
                    a7i.l(hs5Var3, "set1");
                    oj3Var2.c = new sea(hs5Var3, vpaVar, (byte) 1).c();
                }
                boolean z2 = uw3Var3.d;
                a7i.q(((hs5) oj3Var2.c).contains(-2));
                if (z2) {
                    gs5 gs5Var2 = new gs5(4);
                    gs5Var2.g((hs5) oj3Var2.c);
                    gs5Var2.f(2);
                    oj3Var2.c = gs5Var2.h();
                } else {
                    hs5 hs5Var4 = (hs5) oj3Var2.c;
                    int i2 = hs5.c;
                    vpa vpaVar2 = new vpa(2);
                    a7i.l(hs5Var4, "set1");
                    oj3Var2.c = new sea(hs5Var4, vpaVar2, (byte) 1).c();
                }
                uw3Var = new uw3(oj3Var2);
            } else {
                oj3 oj3Var3 = new oj3(hs5Var2);
                ((tr5) oj3Var3.b).d(arrayList2);
                uw3Var = new uw3(oj3Var3);
            }
            arrayList.add(uw3Var);
        }
        rr2 rr2Var2 = new rr2();
        rr2Var2.b = a.b;
        rr2Var2.c = a.c;
        rr2Var2.d = a.d;
        rr2Var2.e = a.e;
        rr2Var2.f = a.f;
        a7i.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
        rr2Var2.b = vr5.q(arrayList);
        this.p = rr2Var2.a();
        this.r = str;
        n9f n9fVar = this.b;
        LogSessionId d = d();
        rr2 rr2Var3 = this.q;
        rr2Var3.getClass();
        hm2 hm2Var = new hm2(rr2Var3, this.f, zjbVar, n9fVar);
        y93.d();
        Context context = this.a;
        rr2 rr2Var4 = this.p;
        rr2Var4.getClass();
        hsi hsiVar = this.g;
        ef3 ef3Var = this.h;
        ac3 ac3Var = this.i;
        wd9 wd9Var = this.c;
        w6b w6bVar = this.m;
        dig digVar = this.j;
        String str2 = this.r;
        str2.getClass();
        dc3 dc3Var = new dc3(context, rr2Var4, n9fVar, hsiVar, ef3Var, ac3Var, wd9Var, w6bVar, hm2Var, zjbVar, d, false, digVar, str2);
        this.o = dc3Var;
        String str3 = dc3Var.n;
        dig digVar2 = dc3Var.m;
        dig digVar3 = dc3Var.p;
        v9f v9fVar = new v9f(dc3Var.a, dc3Var.b, dc3Var.c, dc3Var.d, dc3Var.e, dc3Var.f, dc3Var.g, new tn7(str3, digVar2, digVar3, 0, null), digVar3, dc3Var.i, dc3Var.j, 0L, dc3Var.k, dc3Var.l);
        dc3Var.q = v9fVar;
        v9fVar.e();
        v9fVar.i.j(1);
        synchronized (v9fVar.q) {
            v9fVar.z = 1;
            v9fVar.A = 0;
        }
        String str4 = pjf.a;
        y93.b();
    }
}
