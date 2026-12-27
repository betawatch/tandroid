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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q5e {
    public static final short u;
    public final Context a;
    public final m5e b;
    public final up9 c;
    public final boolean d;
    public final short e;
    public final cl6 f;
    public final tfh g;
    public final oj3 h;
    public final kg3 i;
    public final jb5 j;
    public final Looper k;
    public final tzb l;
    public final qr8 m = new qr8((Object) this, (byte) 23);
    public final pa3 n;
    public ng3 o;
    public uv2 p;
    public uv2 q;
    public String r;
    public o14 s;
    public he9 t;

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    static {
        y57.a("media3.transformer");
        u = (int) (ufe.S() ? 25000L : 10000L);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public q5e(Context context, m5e m5eVar, up9 up9Var, boolean z, long j, cl6 cl6Var, tfh tfhVar, oj3 oj3Var, kg3 kg3Var, jb5 jb5Var, Looper looper, pa3 pa3Var) {
        this.a = context;
        this.b = m5eVar;
        this.c = up9Var;
        this.d = z;
        this.e = (int) j;
        this.f = cl6Var;
        this.g = tfhVar;
        this.h = oj3Var;
        this.i = kg3Var;
        this.j = jb5Var;
        this.k = looper;
        this.n = pa3Var;
        this.l = new tzb(new Handler(looper, null));
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 35 && this.d;
    }

    public final void b() {
        Looper myLooper;
        Looper myLooper2 = Looper.myLooper();
        Looper looper = this.k;
        if (myLooper2 != looper) {
            ujd.b("Transformer is accessed on the wrong thread.");
            return;
        }
        ng3 ng3Var = this.o;
        if (ng3Var == null) {
            c();
            return;
        }
        try {
            ng3Var.a();
            if (myLooper == looper) {
                return;
            }
        } finally {
            x50 x50Var = new x50();
            if (Looper.myLooper() == looper) {
                ng3 ng3Var2 = this.o;
                r3 = ng3Var2 != null ? ng3Var2.b(x50Var) : 0;
                if (a()) {
                    r5 = r3 == 2 ? x50Var.a : -1;
                    if (this.s == null) {
                        d();
                    }
                    o14 o14Var = this.s;
                    o14Var.getClass();
                    o14Var.e(r5);
                }
                this.o = null;
                c();
            }
            ujd.b("Transformer is accessed on the wrong thread.");
        }
        ujd.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        he9 he9Var = this.t;
        if (he9Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) he9Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) he9Var.b).shutdownNow();
            this.t = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LogSessionId d() {
        boolean z;
        uv2 uv2Var;
        if (!a()) {
            return null;
        }
        pa3 pa3Var = this.n;
        pa3Var.getClass();
        n14 n14Var = new n14(pa3Var.a);
        LogSessionId a = n14Var.a();
        String str = vh3.b;
        uv2 uv2Var2 = this.p;
        uv2Var2.getClass();
        boolean z2 = true;
        if (uv2Var2.d.a.isEmpty()) {
            uv2 uv2Var3 = this.p;
            uv2Var3.getClass();
            if (!hxg.a(uv2Var3.b, new r20((byte) 6))) {
                z = false;
                uv2Var = this.p;
                uv2Var.getClass();
                if (uv2Var.d.b.isEmpty()) {
                    uv2 uv2Var4 = this.p;
                    uv2Var4.getClass();
                    if (!hxg.a(uv2Var4.b, new r20((byte) 7))) {
                        z2 = false;
                    }
                }
                this.s = new o14(n14Var, str, z, z2);
                return a;
            }
        }
        z = true;
        uv2Var = this.p;
        uv2Var.getClass();
        if (uv2Var.d.b.isEmpty()) {
        }
        this.s = new o14(n14Var, str, z, z2);
        return a;
    }

    public final void e(k14 k14Var, String str) {
        l14 l14Var;
        tzb tzbVar = this.l;
        d16 d16Var = l14.e;
        rl2 rl2Var = new rl2((byte) 25);
        ((p06) rl2Var.b).c(k14Var);
        l14 l14Var2 = new l14(rl2Var);
        p06 p06Var = new p06(4);
        p06Var.c(l14Var2);
        p06Var.f(new l14[0]);
        up9 g = p06Var.g();
        uv2 uv2Var = new uv2();
        v2h.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        uv2Var.b = r06.q(g);
        uv2Var.c = nch.e;
        uv2Var.d = r14.c;
        uv2 a = uv2Var.a();
        if (Looper.myLooper() != this.k) {
            ujd.b("Transformer is accessed on the wrong thread.");
            return;
        }
        v2h.p("There is already an export in progress.", this.o == null);
        long j = this.e;
        if (j != -9223372036854775807L) {
            tjd tjdVar = new tjd((Object) this, (byte) 9);
            he9 he9Var = new he9(j, tjdVar);
            this.t = he9Var;
            he9Var.d = ((ScheduledExecutorService) he9Var.b).schedule(new xpe(tjdVar, (byte) 23), he9Var.a, TimeUnit.MILLISECONDS);
        }
        this.q = a;
        ArrayList arrayList = new ArrayList();
        uv4 listIterator = a.b.listIterator(0);
        while (listIterator.hasNext()) {
            l14 l14Var3 = (l14) listIterator.next();
            ArrayList arrayList2 = new ArrayList();
            uv4 listIterator2 = l14Var3.a.listIterator(0);
            while (listIterator2.hasNext()) {
                k14 k14Var2 = (k14) listIterator2.next();
                v2h.q(k14Var2.h.isEmpty());
                j14 a2 = k14Var2.a();
                a2.h = r06.q(r06.u(new tvd((byte) 1)));
                arrayList2.add(new k14(a2));
            }
            v2h.f(!arrayList2.isEmpty());
            d16 d16Var2 = l14Var3.b;
            if (d16Var2.contains(-2)) {
                rl2 rl2Var2 = new rl2(arrayList2);
                boolean z = l14Var3.c;
                v2h.q(((d16) rl2Var2.c).contains(-2));
                if (z) {
                    c16 c16Var = new c16(4);
                    c16Var.g((d16) rl2Var2.c);
                    c16Var.c(1);
                    rl2Var2.c = c16Var.h();
                } else {
                    d16 d16Var3 = (d16) rl2Var2.c;
                    int i = d16.c;
                    u4b u4bVar = new u4b(1);
                    v2h.l(d16Var3, "set1");
                    rl2Var2.c = d16.q(new ssa(d16Var3, u4bVar, (byte) 1));
                }
                boolean z2 = l14Var3.d;
                v2h.q(((d16) rl2Var2.c).contains(-2));
                if (z2) {
                    c16 c16Var2 = new c16(4);
                    c16Var2.g((d16) rl2Var2.c);
                    c16Var2.c(2);
                    rl2Var2.c = c16Var2.h();
                } else {
                    d16 d16Var4 = (d16) rl2Var2.c;
                    int i2 = d16.c;
                    u4b u4bVar2 = new u4b(2);
                    v2h.l(d16Var4, "set1");
                    rl2Var2.c = d16.q(new ssa(d16Var4, u4bVar2, (byte) 1));
                }
                l14Var = new l14(rl2Var2);
            } else {
                rl2 rl2Var3 = new rl2(d16Var2);
                ((p06) rl2Var3.b).d(arrayList2);
                l14Var = new l14(rl2Var3);
            }
            arrayList.add(l14Var);
        }
        uv2 uv2Var2 = new uv2();
        uv2Var2.b = a.b;
        uv2Var2.c = a.c;
        uv2Var2.d = a.d;
        uv2Var2.e = a.e;
        uv2Var2.f = a.f;
        v2h.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
        uv2Var2.b = r06.q(arrayList);
        this.p = uv2Var2.a();
        this.r = str;
        m5e m5eVar = this.b;
        LogSessionId d = d();
        uv2 uv2Var3 = this.q;
        uv2Var3.getClass();
        iq2 iq2Var = new iq2(uv2Var3, this.f, tzbVar, m5eVar);
        ie3.d();
        Context context = this.a;
        uv2 uv2Var4 = this.p;
        uv2Var4.getClass();
        tfh tfhVar = this.g;
        oj3 oj3Var = this.h;
        kg3 kg3Var = this.i;
        up9 up9Var = this.c;
        qr8 qr8Var = this.m;
        jb5 jb5Var = this.j;
        String str2 = this.r;
        str2.getClass();
        ng3 ng3Var = new ng3(context, uv2Var4, m5eVar, tfhVar, oj3Var, kg3Var, up9Var, qr8Var, iq2Var, tzbVar, d, false, jb5Var, str2);
        this.o = ng3Var;
        String str3 = ng3Var.n;
        jb5 jb5Var2 = ng3Var.m;
        jb5 jb5Var3 = ng3Var.p;
        u5e u5eVar = new u5e(ng3Var.a, ng3Var.b, ng3Var.c, ng3Var.d, ng3Var.e, ng3Var.f, ng3Var.g, new jx7(str3, jb5Var2, jb5Var3, 0, null), jb5Var3, ng3Var.i, ng3Var.j, 0L, ng3Var.k, ng3Var.l);
        ng3Var.q = u5eVar;
        u5eVar.e();
        u5eVar.i.j(1);
        synchronized (u5eVar.q) {
            u5eVar.z = 1;
            u5eVar.A = 0;
        }
        String str4 = ufe.a;
        ie3.b();
    }
}
