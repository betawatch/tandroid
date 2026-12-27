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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c7e {
    public static final short u;
    public final Context a;
    public final y6e b;
    public final tq9 c;
    public final boolean d;
    public final short e;
    public final el6 f;
    public final ihh g;
    public final pj3 h;
    public final lg3 i;
    public final kb5 j;
    public final Looper k;
    public final a1c l;
    public final qs8 m = new qs8((Object) this, (byte) 23);
    public final qa3 n;
    public og3 o;
    public vv2 p;
    public vv2 q;
    public String r;
    public p14 s;
    public hf9 t;

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    static {
        m67.a("media3.transformer");
        u = (int) (ghe.S() ? 25000L : 10000L);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public c7e(Context context, y6e y6eVar, tq9 tq9Var, boolean z, long j, el6 el6Var, ihh ihhVar, pj3 pj3Var, lg3 lg3Var, kb5 kb5Var, Looper looper, qa3 qa3Var) {
        this.a = context;
        this.b = y6eVar;
        this.c = tq9Var;
        this.d = z;
        this.e = (int) j;
        this.f = el6Var;
        this.g = ihhVar;
        this.h = pj3Var;
        this.i = lg3Var;
        this.j = kb5Var;
        this.k = looper;
        this.n = qa3Var;
        this.l = new a1c(new Handler(looper, null));
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 35 && this.d;
    }

    public final void b() {
        Looper myLooper;
        Looper myLooper2 = Looper.myLooper();
        Looper looper = this.k;
        if (myLooper2 != looper) {
            dld.b("Transformer is accessed on the wrong thread.");
            return;
        }
        og3 og3Var = this.o;
        if (og3Var == null) {
            c();
            return;
        }
        try {
            og3Var.a();
            if (myLooper == looper) {
                return;
            }
        } finally {
            x50 x50Var = new x50();
            if (Looper.myLooper() == looper) {
                og3 og3Var2 = this.o;
                r3 = og3Var2 != null ? og3Var2.b(x50Var) : 0;
                if (a()) {
                    r5 = r3 == 2 ? x50Var.a : -1;
                    if (this.s == null) {
                        d();
                    }
                    p14 p14Var = this.s;
                    p14Var.getClass();
                    p14Var.e(r5);
                }
                this.o = null;
                c();
            }
            dld.b("Transformer is accessed on the wrong thread.");
        }
        dld.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        hf9 hf9Var = this.t;
        if (hf9Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) hf9Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) hf9Var.b).shutdownNow();
            this.t = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LogSessionId d() {
        boolean z;
        vv2 vv2Var;
        if (!a()) {
            return null;
        }
        qa3 qa3Var = this.n;
        qa3Var.getClass();
        o14 o14Var = new o14(qa3Var.a);
        LogSessionId a = o14Var.a();
        String str = wh3.b;
        vv2 vv2Var2 = this.p;
        vv2Var2.getClass();
        boolean z2 = true;
        if (vv2Var2.d.a.isEmpty()) {
            vv2 vv2Var3 = this.p;
            vv2Var3.getClass();
            if (!hyg.a(vv2Var3.b, new r20((byte) 6))) {
                z = false;
                vv2Var = this.p;
                vv2Var.getClass();
                if (vv2Var.d.b.isEmpty()) {
                    vv2 vv2Var4 = this.p;
                    vv2Var4.getClass();
                    if (!hyg.a(vv2Var4.b, new r20((byte) 7))) {
                        z2 = false;
                    }
                }
                this.s = new p14(o14Var, str, z, z2);
                return a;
            }
        }
        z = true;
        vv2Var = this.p;
        vv2Var.getClass();
        if (vv2Var.d.b.isEmpty()) {
        }
        this.s = new p14(o14Var, str, z, z2);
        return a;
    }

    public final void e(l14 l14Var, String str) {
        m14 m14Var;
        a1c a1cVar = this.l;
        f16 f16Var = m14.e;
        sl2 sl2Var = new sl2((byte) 25);
        ((r06) sl2Var.b).c(l14Var);
        m14 m14Var2 = new m14(sl2Var);
        r06 r06Var = new r06(4);
        r06Var.c(m14Var2);
        r06Var.f(new m14[0]);
        tq9 g = r06Var.g();
        vv2 vv2Var = new vv2();
        i4h.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        vv2Var.b = t06.q(g);
        vv2Var.c = ceh.e;
        vv2Var.d = s14.c;
        vv2 a = vv2Var.a();
        if (Looper.myLooper() != this.k) {
            dld.b("Transformer is accessed on the wrong thread.");
            return;
        }
        i4h.p("There is already an export in progress.", this.o == null);
        long j = this.e;
        if (j != -9223372036854775807L) {
            ryb rybVar = new ryb((Object) this, (byte) 11);
            hf9 hf9Var = new hf9(j, rybVar);
            this.t = hf9Var;
            hf9Var.d = ((ScheduledExecutorService) hf9Var.b).schedule(new mre(rybVar, (byte) 23), hf9Var.a, TimeUnit.MILLISECONDS);
        }
        this.q = a;
        ArrayList arrayList = new ArrayList();
        vv4 listIterator = a.b.listIterator(0);
        while (listIterator.hasNext()) {
            m14 m14Var3 = (m14) listIterator.next();
            ArrayList arrayList2 = new ArrayList();
            vv4 listIterator2 = m14Var3.a.listIterator(0);
            while (listIterator2.hasNext()) {
                l14 l14Var2 = (l14) listIterator2.next();
                i4h.q(l14Var2.h.isEmpty());
                k14 a2 = l14Var2.a();
                a2.h = t06.q(t06.u(new gxd((byte) 1)));
                arrayList2.add(new l14(a2));
            }
            i4h.f(!arrayList2.isEmpty());
            f16 f16Var2 = m14Var3.b;
            if (f16Var2.contains(-2)) {
                sl2 sl2Var2 = new sl2(arrayList2);
                boolean z = m14Var3.c;
                i4h.q(((f16) sl2Var2.c).contains(-2));
                if (z) {
                    e16 e16Var = new e16(4);
                    e16Var.g((f16) sl2Var2.c);
                    e16Var.c(1);
                    sl2Var2.c = e16Var.h();
                } else {
                    f16 f16Var3 = (f16) sl2Var2.c;
                    int i = f16.c;
                    t5b t5bVar = new t5b(1);
                    i4h.l(f16Var3, "set1");
                    sl2Var2.c = f16.q(new sta(f16Var3, t5bVar, (byte) 1));
                }
                boolean z2 = m14Var3.d;
                i4h.q(((f16) sl2Var2.c).contains(-2));
                if (z2) {
                    e16 e16Var2 = new e16(4);
                    e16Var2.g((f16) sl2Var2.c);
                    e16Var2.c(2);
                    sl2Var2.c = e16Var2.h();
                } else {
                    f16 f16Var4 = (f16) sl2Var2.c;
                    int i2 = f16.c;
                    t5b t5bVar2 = new t5b(2);
                    i4h.l(f16Var4, "set1");
                    sl2Var2.c = f16.q(new sta(f16Var4, t5bVar2, (byte) 1));
                }
                m14Var = new m14(sl2Var2);
            } else {
                sl2 sl2Var3 = new sl2(f16Var2);
                ((r06) sl2Var3.b).d(arrayList2);
                m14Var = new m14(sl2Var3);
            }
            arrayList.add(m14Var);
        }
        vv2 vv2Var2 = new vv2();
        vv2Var2.b = a.b;
        vv2Var2.c = a.c;
        vv2Var2.d = a.d;
        vv2Var2.e = a.e;
        vv2Var2.f = a.f;
        i4h.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
        vv2Var2.b = t06.q(arrayList);
        this.p = vv2Var2.a();
        this.r = str;
        y6e y6eVar = this.b;
        LogSessionId d = d();
        vv2 vv2Var3 = this.q;
        vv2Var3.getClass();
        jq2 jq2Var = new jq2(vv2Var3, this.f, a1cVar, y6eVar);
        je3.d();
        Context context = this.a;
        vv2 vv2Var4 = this.p;
        vv2Var4.getClass();
        ihh ihhVar = this.g;
        pj3 pj3Var = this.h;
        lg3 lg3Var = this.i;
        tq9 tq9Var = this.c;
        qs8 qs8Var = this.m;
        kb5 kb5Var = this.j;
        String str2 = this.r;
        str2.getClass();
        og3 og3Var = new og3(context, vv2Var4, y6eVar, ihhVar, pj3Var, lg3Var, tq9Var, qs8Var, jq2Var, a1cVar, d, false, kb5Var, str2);
        this.o = og3Var;
        String str3 = og3Var.n;
        kb5 kb5Var2 = og3Var.m;
        kb5 kb5Var3 = og3Var.p;
        g7e g7eVar = new g7e(og3Var.a, og3Var.b, og3Var.c, og3Var.d, og3Var.e, og3Var.f, og3Var.g, new xx7(str3, kb5Var2, kb5Var3, 0, null), kb5Var3, og3Var.i, og3Var.j, 0L, og3Var.k, og3Var.l);
        og3Var.q = g7eVar;
        g7eVar.e();
        g7eVar.i.j(1);
        synchronized (g7eVar.q) {
            g7eVar.z = 1;
            g7eVar.A = 0;
        }
        String str4 = ghe.a;
        je3.b();
    }
}
