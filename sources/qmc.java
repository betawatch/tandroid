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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qmc {
    public static final short u;
    public final Context a;
    public final mmc b;
    public final zp9 c;
    public final boolean d;
    public final short e;
    public final il6 f;
    public final twf g;
    public final wj3 h;
    public final rg3 i;
    public final ci3 j;
    public final Looper k;
    public final a0c l;
    public final r29 m = new r29((Object) this, (byte) 22);
    public final zl0 n;
    public ug3 o;
    public bw2 p;
    public bw2 q;
    public String r;
    public s14 s;
    public le9 t;

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    static {
        e67.a("media3.transformer");
        u = (int) (swc.S() ? 25000L : 10000L);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public qmc(Context context, mmc mmcVar, zp9 zp9Var, boolean z, long j, il6 il6Var, twf twfVar, wj3 wj3Var, rg3 rg3Var, ci3 ci3Var, Looper looper, zl0 zl0Var) {
        this.a = context;
        this.b = mmcVar;
        this.c = zp9Var;
        this.d = z;
        this.e = (int) j;
        this.f = il6Var;
        this.g = twfVar;
        this.h = wj3Var;
        this.i = rg3Var;
        this.j = ci3Var;
        this.k = looper;
        this.n = zl0Var;
        this.l = new a0c(new Handler(looper, null));
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 35 && this.d;
    }

    public final void b() {
        Looper myLooper;
        Looper myLooper2 = Looper.myLooper();
        Looper looper = this.k;
        if (myLooper2 != looper) {
            qac.g("Transformer is accessed on the wrong thread.");
            return;
        }
        ug3 ug3Var = this.o;
        if (ug3Var == null) {
            c();
            return;
        }
        try {
            ug3Var.a();
            if (myLooper == looper) {
                return;
            }
        } finally {
            z50 z50Var = new z50();
            if (Looper.myLooper() == looper) {
                ug3 ug3Var2 = this.o;
                r3 = ug3Var2 != null ? ug3Var2.b(z50Var) : 0;
                if (a()) {
                    r5 = r3 == 2 ? z50Var.a : -1;
                    if (this.s == null) {
                        d();
                    }
                    s14 s14Var = this.s;
                    s14Var.getClass();
                    s14Var.e(r5);
                }
                this.o = null;
                c();
            }
            qac.g("Transformer is accessed on the wrong thread.");
        }
        qac.g("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        le9 le9Var = this.t;
        if (le9Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) le9Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) le9Var.b).shutdownNow();
            this.t = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LogSessionId d() {
        boolean z;
        bw2 bw2Var;
        if (!a()) {
            return null;
        }
        zl0 zl0Var = this.n;
        zl0Var.getClass();
        r14 r14Var = new r14(zl0Var.a);
        LogSessionId a = r14Var.a();
        String str = di3.b;
        bw2 bw2Var2 = this.p;
        bw2Var2.getClass();
        boolean z2 = true;
        if (bw2Var2.d.a.isEmpty()) {
            bw2 bw2Var3 = this.p;
            bw2Var3.getClass();
            if (!sdf.a(bw2Var3.b, new t20((byte) 6))) {
                z = false;
                bw2Var = this.p;
                bw2Var.getClass();
                if (bw2Var.d.b.isEmpty()) {
                    bw2 bw2Var4 = this.p;
                    bw2Var4.getClass();
                    if (!sdf.a(bw2Var4.b, new t20((byte) 7))) {
                        z2 = false;
                    }
                }
                this.s = new s14(r14Var, str, z, z2);
                return a;
            }
        }
        z = true;
        bw2Var = this.p;
        bw2Var.getClass();
        if (bw2Var.d.b.isEmpty()) {
        }
        this.s = new s14(r14Var, str, z, z2);
        return a;
    }

    public final void e(o14 o14Var, String str) {
        p14 p14Var;
        a0c a0cVar = this.l;
        j16 j16Var = p14.e;
        zl2 zl2Var = new zl2((byte) 25);
        ((v06) zl2Var.b).c(o14Var);
        p14 p14Var2 = new p14(zl2Var);
        v06 v06Var = new v06(4);
        v06Var.c(p14Var2);
        v06Var.f(new p14[0]);
        zp9 g = v06Var.g();
        bw2 bw2Var = new bw2();
        tjf.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        bw2Var.b = x06.q(g);
        bw2Var.c = ntf.e;
        bw2Var.d = v14.c;
        bw2 a = bw2Var.a();
        if (Looper.myLooper() != this.k) {
            qac.g("Transformer is accessed on the wrong thread.");
            return;
        }
        tjf.p("There is already an export in progress.", this.o == null);
        long j = this.e;
        if (j != -9223372036854775807L) {
            p0c p0cVar = new p0c((Object) this, (byte) 9);
            le9 le9Var = new le9(j, p0cVar);
            this.t = le9Var;
            le9Var.d = ((ScheduledExecutorService) le9Var.b).schedule(new z5d(p0cVar, (byte) 25), le9Var.a, TimeUnit.MILLISECONDS);
        }
        this.q = a;
        ArrayList arrayList = new ArrayList();
        zv4 listIterator = a.b.listIterator(0);
        while (listIterator.hasNext()) {
            p14 p14Var3 = (p14) listIterator.next();
            ArrayList arrayList2 = new ArrayList();
            zv4 listIterator2 = p14Var3.a.listIterator(0);
            while (listIterator2.hasNext()) {
                o14 o14Var2 = (o14) listIterator2.next();
                tjf.q(o14Var2.h.isEmpty());
                n14 a2 = o14Var2.a();
                a2.h = x06.q(x06.u(new rcc((byte) 1)));
                arrayList2.add(new o14(a2));
            }
            tjf.f(!arrayList2.isEmpty());
            j16 j16Var2 = p14Var3.b;
            if (j16Var2.contains(-2)) {
                zl2 zl2Var2 = new zl2(arrayList2);
                boolean z = p14Var3.c;
                tjf.q(((j16) zl2Var2.c).contains(-2));
                if (z) {
                    i16 i16Var = new i16(4);
                    i16Var.g((j16) zl2Var2.c);
                    i16Var.c(1);
                    zl2Var2.c = i16Var.h();
                } else {
                    j16 j16Var3 = (j16) zl2Var2.c;
                    int i = j16.c;
                    b5b b5bVar = new b5b(1);
                    tjf.l(j16Var3, "set1");
                    zl2Var2.c = j16.q(new zsa(j16Var3, b5bVar, (byte) 1));
                }
                boolean z2 = p14Var3.d;
                tjf.q(((j16) zl2Var2.c).contains(-2));
                if (z2) {
                    i16 i16Var2 = new i16(4);
                    i16Var2.g((j16) zl2Var2.c);
                    i16Var2.c(2);
                    zl2Var2.c = i16Var2.h();
                } else {
                    j16 j16Var4 = (j16) zl2Var2.c;
                    int i2 = j16.c;
                    b5b b5bVar2 = new b5b(2);
                    tjf.l(j16Var4, "set1");
                    zl2Var2.c = j16.q(new zsa(j16Var4, b5bVar2, (byte) 1));
                }
                p14Var = new p14(zl2Var2);
            } else {
                zl2 zl2Var3 = new zl2(j16Var2);
                ((v06) zl2Var3.b).d(arrayList2);
                p14Var = new p14(zl2Var3);
            }
            arrayList.add(p14Var);
        }
        bw2 bw2Var2 = new bw2();
        bw2Var2.b = a.b;
        bw2Var2.c = a.c;
        bw2Var2.d = a.d;
        bw2Var2.e = a.e;
        bw2Var2.f = a.f;
        tjf.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
        bw2Var2.b = x06.q(arrayList);
        this.p = bw2Var2.a();
        this.r = str;
        mmc mmcVar = this.b;
        LogSessionId d = d();
        bw2 bw2Var3 = this.q;
        bw2Var3.getClass();
        pq2 pq2Var = new pq2(bw2Var3, this.f, a0cVar, mmcVar);
        pe3.d();
        Context context = this.a;
        bw2 bw2Var4 = this.p;
        bw2Var4.getClass();
        twf twfVar = this.g;
        wj3 wj3Var = this.h;
        rg3 rg3Var = this.i;
        zp9 zp9Var = this.c;
        r29 r29Var = this.m;
        ci3 ci3Var = this.j;
        String str2 = this.r;
        str2.getClass();
        ug3 ug3Var = new ug3(context, bw2Var4, mmcVar, twfVar, wj3Var, rg3Var, zp9Var, r29Var, pq2Var, a0cVar, d, false, ci3Var, str2);
        this.o = ug3Var;
        String str3 = ug3Var.n;
        ci3 ci3Var2 = ug3Var.m;
        m3a m3aVar = ug3Var.p;
        umc umcVar = new umc(ug3Var.a, ug3Var.b, ug3Var.c, ug3Var.d, ug3Var.e, ug3Var.f, ug3Var.g, new nx7(str3, ci3Var2, m3aVar, 0, null), m3aVar, ug3Var.i, ug3Var.j, 0L, ug3Var.k, ug3Var.l);
        ug3Var.q = umcVar;
        umcVar.e();
        umcVar.i.j(1);
        synchronized (umcVar.q) {
            umcVar.z = 1;
            umcVar.A = 0;
        }
        String str4 = swc.a;
        pe3.b();
    }
}
