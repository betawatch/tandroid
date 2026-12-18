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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ulc {
    public static final short u;
    public final Context a;
    public final qlc b;
    public final hp9 c;
    public final boolean d;
    public final short e;
    public final bk6 f;
    public final pvf g;
    public final ui3 h;
    public final pf3 i;
    public final ah3 j;
    public final Looper k;
    public final fzb l;
    public final d99 m = new d99((Object) this, (byte) 18);
    public final zk0 n;
    public sf3 o;
    public av2 p;
    public av2 q;
    public String r;
    public n04 s;
    public sd9 t;

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    static {
        h57.a("media3.transformer");
        u = (int) (ovc.S() ? 25000L : 10000L);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public ulc(Context context, qlc qlcVar, hp9 hp9Var, boolean z, long j, bk6 bk6Var, pvf pvfVar, ui3 ui3Var, pf3 pf3Var, ah3 ah3Var, Looper looper, zk0 zk0Var) {
        this.a = context;
        this.b = qlcVar;
        this.c = hp9Var;
        this.d = z;
        this.e = (int) j;
        this.f = bk6Var;
        this.g = pvfVar;
        this.h = ui3Var;
        this.i = pf3Var;
        this.j = ah3Var;
        this.k = looper;
        this.n = zk0Var;
        this.l = new fzb(new Handler(looper, null));
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 35 && this.d;
    }

    public final void b() {
        Looper myLooper;
        Looper myLooper2 = Looper.myLooper();
        Looper looper = this.k;
        if (myLooper2 != looper) {
            wzb.b("Transformer is accessed on the wrong thread.");
            return;
        }
        sf3 sf3Var = this.o;
        if (sf3Var == null) {
            c();
            return;
        }
        try {
            sf3Var.a();
            if (myLooper == looper) {
                return;
            }
        } finally {
            z40 z40Var = new z40();
            if (Looper.myLooper() == looper) {
                sf3 sf3Var2 = this.o;
                r3 = sf3Var2 != null ? sf3Var2.b(z40Var) : 0;
                if (a()) {
                    r5 = r3 == 2 ? z40Var.a : -1;
                    if (this.s == null) {
                        d();
                    }
                    n04 n04Var = this.s;
                    n04Var.getClass();
                    n04Var.e(r5);
                }
                this.o = null;
                c();
            }
            wzb.b("Transformer is accessed on the wrong thread.");
        }
        wzb.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        sd9 sd9Var = this.t;
        if (sd9Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) sd9Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) sd9Var.b).shutdownNow();
            this.t = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LogSessionId d() {
        boolean z;
        av2 av2Var;
        if (!a()) {
            return null;
        }
        zk0 zk0Var = this.n;
        zk0Var.getClass();
        m04 m04Var = new m04(zk0Var.a);
        LogSessionId a = m04Var.a();
        String str = bh3.b;
        av2 av2Var2 = this.p;
        av2Var2.getClass();
        boolean z2 = true;
        if (av2Var2.d.a.isEmpty()) {
            av2 av2Var3 = this.p;
            av2Var3.getClass();
            if (!kcf.a(av2Var3.b, new t10((byte) 6))) {
                z = false;
                av2Var = this.p;
                av2Var.getClass();
                if (av2Var.d.b.isEmpty()) {
                    av2 av2Var4 = this.p;
                    av2Var4.getClass();
                    if (!kcf.a(av2Var4.b, new t10((byte) 7))) {
                        z2 = false;
                    }
                }
                this.s = new n04(m04Var, str, z, z2);
                return a;
            }
        }
        z = true;
        av2Var = this.p;
        av2Var.getClass();
        if (av2Var.d.b.isEmpty()) {
        }
        this.s = new n04(m04Var, str, z, z2);
        return a;
    }

    public final void e(j04 j04Var, String str) {
        k04 k04Var;
        fzb fzbVar = this.l;
        g06 g06Var = k04.e;
        o97 o97Var = new o97((byte) 24);
        ((sz5) o97Var.a).c(j04Var);
        k04 k04Var2 = new k04(o97Var);
        sz5 sz5Var = new sz5(4);
        sz5Var.c(k04Var2);
        sz5Var.f(new k04[0]);
        hp9 g = sz5Var.g();
        av2 av2Var = new av2();
        nif.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        av2Var.b = uz5.q(g);
        av2Var.c = jsf.e;
        av2Var.d = q04.c;
        av2 a = av2Var.a();
        if (Looper.myLooper() != this.k) {
            wzb.b("Transformer is accessed on the wrong thread.");
            return;
        }
        nif.p("There is already an export in progress.", this.o == null);
        long j = this.e;
        if (j != -9223372036854775807L) {
            t6c t6cVar = new t6c((Object) this, (byte) 5);
            sd9 sd9Var = new sd9(j, t6cVar);
            this.t = sd9Var;
            sd9Var.d = ((ScheduledExecutorService) sd9Var.b).schedule(new m6d(t6cVar, (byte) 19), sd9Var.a, TimeUnit.MILLISECONDS);
        }
        this.q = a;
        ArrayList arrayList = new ArrayList();
        xu4 listIterator = a.b.listIterator(0);
        while (listIterator.hasNext()) {
            k04 k04Var3 = (k04) listIterator.next();
            ArrayList arrayList2 = new ArrayList();
            xu4 listIterator2 = k04Var3.a.listIterator(0);
            while (listIterator2.hasNext()) {
                j04 j04Var2 = (j04) listIterator2.next();
                nif.q(j04Var2.h.isEmpty());
                i04 a2 = j04Var2.a();
                a2.h = uz5.q(uz5.u(new wbc((byte) 1)));
                arrayList2.add(new j04(a2));
            }
            nif.f(!arrayList2.isEmpty());
            g06 g06Var2 = k04Var3.b;
            if (g06Var2.contains(-2)) {
                o97 o97Var2 = new o97();
                int i = g06.c;
                o97Var2.b = new e4b(-2);
                sz5 sz5Var2 = new sz5(4);
                sz5Var2.d(arrayList2);
                o97Var2.a = sz5Var2;
                boolean z = k04Var3.c;
                nif.q(((g06) o97Var2.b).contains(-2));
                if (z) {
                    f06 f06Var = new f06(4);
                    f06Var.g((g06) o97Var2.b);
                    f06Var.c(1);
                    o97Var2.b = f06Var.h();
                } else {
                    g06 g06Var3 = (g06) o97Var2.b;
                    int i2 = g06.c;
                    e4b e4bVar = new e4b(1);
                    nif.l(g06Var3, "set1");
                    o97Var2.b = g06.q(new isa(g06Var3, e4bVar, (byte) 1));
                }
                boolean z2 = k04Var3.d;
                nif.q(((g06) o97Var2.b).contains(-2));
                if (z2) {
                    f06 f06Var2 = new f06(4);
                    f06Var2.g((g06) o97Var2.b);
                    f06Var2.c(2);
                    o97Var2.b = f06Var2.h();
                } else {
                    g06 g06Var4 = (g06) o97Var2.b;
                    int i3 = g06.c;
                    e4b e4bVar2 = new e4b(2);
                    nif.l(g06Var4, "set1");
                    o97Var2.b = g06.q(new isa(g06Var4, e4bVar2, (byte) 1));
                }
                k04Var = new k04(o97Var2);
            } else {
                o97 o97Var3 = new o97();
                nif.q(!g06Var2.isEmpty());
                nif.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", k04.e.containsAll(g06Var2));
                o97Var3.b = g06.q(g06Var2);
                o97Var3.a = new sz5(4);
                ((sz5) o97Var3.a).d(arrayList2);
                k04Var = new k04(o97Var3);
            }
            arrayList.add(k04Var);
        }
        av2 av2Var2 = new av2();
        av2Var2.b = a.b;
        av2Var2.c = a.c;
        av2Var2.d = a.d;
        av2Var2.e = a.e;
        av2Var2.f = a.f;
        nif.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
        av2Var2.b = uz5.q(arrayList);
        this.p = av2Var2.a();
        this.r = str;
        qlc qlcVar = this.b;
        LogSessionId d = d();
        av2 av2Var3 = this.q;
        av2Var3.getClass();
        pp2 pp2Var = new pp2(av2Var3, this.f, fzbVar, qlcVar);
        nd3.d();
        Context context = this.a;
        av2 av2Var4 = this.p;
        av2Var4.getClass();
        pvf pvfVar = this.g;
        ui3 ui3Var = this.h;
        pf3 pf3Var = this.i;
        hp9 hp9Var = this.c;
        d99 d99Var = this.m;
        ah3 ah3Var = this.j;
        String str2 = this.r;
        str2.getClass();
        sf3 sf3Var = new sf3(context, av2Var4, qlcVar, pvfVar, ui3Var, pf3Var, hp9Var, d99Var, pp2Var, fzbVar, d, false, ah3Var, str2);
        this.o = sf3Var;
        String str3 = sf3Var.n;
        ah3 ah3Var2 = sf3Var.m;
        y2a y2aVar = sf3Var.p;
        ylc ylcVar = new ylc(sf3Var.a, sf3Var.b, sf3Var.c, sf3Var.d, sf3Var.e, sf3Var.f, sf3Var.g, new qw7(str3, ah3Var2, y2aVar, 0, null), y2aVar, sf3Var.i, sf3Var.j, 0L, sf3Var.k, sf3Var.l);
        sf3Var.q = ylcVar;
        ylcVar.e();
        ylcVar.i.j(1);
        synchronized (ylcVar.q) {
            ylcVar.z = 1;
            ylcVar.A = 0;
        }
        String str4 = ovc.a;
        nd3.b();
    }
}
