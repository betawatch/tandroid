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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s9f {
    public static final short u;
    public final Context a;
    public final o9f b;
    public final da9 c;
    public final boolean d;
    public final short e;
    public final m96 f;
    public final asi g;
    public final ae3 h;
    public final va3 i;
    public final ya3 j;
    public final Looper k;
    public final reb l;
    public final pcb m = new pcb(this, 5);
    public final m13 n;
    public za3 o;
    public vq2 p;
    public vq2 q;
    public String r;
    public mv3 s;
    public iz8 t;

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    static {
        qu6.a("media3.transformer");
        u = (int) (ojf.S() ? 25000L : 10000L);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public s9f(Context context, o9f o9fVar, da9 da9Var, boolean z, long j, m96 m96Var, asi asiVar, ae3 ae3Var, va3 va3Var, ya3 ya3Var, Looper looper, m13 m13Var) {
        this.a = context;
        this.b = o9fVar;
        this.c = da9Var;
        this.d = z;
        this.e = (int) j;
        this.f = m96Var;
        this.g = asiVar;
        this.h = ae3Var;
        this.i = va3Var;
        this.j = ya3Var;
        this.k = looper;
        this.n = m13Var;
        this.l = new reb(new Handler(looper, null));
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 35 && this.d;
    }

    public final void b() {
        Looper myLooper;
        Looper myLooper2 = Looper.myLooper();
        Looper looper = this.k;
        if (myLooper2 != looper) {
            fce.b("Transformer is accessed on the wrong thread.");
            return;
        }
        za3 za3Var = this.o;
        if (za3Var == null) {
            c();
            return;
        }
        try {
            za3Var.a();
            if (myLooper == looper) {
                return;
            }
        } finally {
            c50 c50Var = new c50();
            if (Looper.myLooper() == looper) {
                za3 za3Var2 = this.o;
                r3 = za3Var2 != null ? za3Var2.b(c50Var) : 0;
                if (a()) {
                    r5 = r3 == 2 ? c50Var.a : -1;
                    if (this.s == null) {
                        d();
                    }
                    mv3 mv3Var = this.s;
                    mv3Var.getClass();
                    mv3Var.e(r5);
                }
                this.o = null;
                c();
            }
            fce.b("Transformer is accessed on the wrong thread.");
        }
        fce.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        iz8 iz8Var = this.t;
        if (iz8Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) iz8Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) iz8Var.b).shutdownNow();
            this.t = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LogSessionId d() {
        boolean z;
        vq2 vq2Var;
        if (!a()) {
            return null;
        }
        m13 m13Var = this.n;
        m13Var.getClass();
        lv3 lv3Var = new lv3(m13Var.a);
        LogSessionId a = lv3Var.a();
        String str = hc3.b;
        vq2 vq2Var2 = this.p;
        vq2Var2.getClass();
        boolean z2 = true;
        if (vq2Var2.d.a.isEmpty()) {
            vq2 vq2Var3 = this.p;
            vq2Var3.getClass();
            if (!p1i.a(vq2Var3.b, new w10((byte) 6))) {
                z = false;
                vq2Var = this.p;
                vq2Var.getClass();
                if (vq2Var.d.b.isEmpty()) {
                    vq2 vq2Var4 = this.p;
                    vq2Var4.getClass();
                    if (!p1i.a(vq2Var4.b, new w10((byte) 7))) {
                        z2 = false;
                    }
                }
                this.s = new mv3(lv3Var, str, z, z2);
                return a;
            }
        }
        z = true;
        vq2Var = this.p;
        vq2Var.getClass();
        if (vq2Var.d.b.isEmpty()) {
        }
        this.s = new mv3(lv3Var, str, z, z2);
        return a;
    }

    public final void e(iv3 iv3Var, String str) {
        jv3 jv3Var;
        reb rebVar = this.l;
        jq5 jq5Var = jv3.e;
        cu3 cu3Var = new cu3((byte) 1);
        ((vp5) cu3Var.b).c(iv3Var);
        jv3 jv3Var2 = new jv3(cu3Var);
        vp5 vp5Var = new vp5(4);
        vp5Var.c(jv3Var2);
        vp5Var.f(new jv3[0]);
        da9 g = vp5Var.g();
        vq2 vq2Var = new vq2();
        d7i.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        vq2Var.b = xp5.q(g);
        vq2Var.c = kfi.d;
        vq2Var.d = pv3.c;
        vq2 a = vq2Var.a();
        if (Looper.myLooper() != this.k) {
            fce.b("Transformer is accessed on the wrong thread.");
            return;
        }
        d7i.p("There is already an export in progress.", this.o == null);
        long j = this.e;
        if (j != -9223372036854775807L) {
            d4b d4bVar = new d4b((Object) this, (byte) 13);
            iz8 iz8Var = new iz8(j, d4bVar);
            this.t = iz8Var;
            iz8Var.d = ((ScheduledExecutorService) iz8Var.b).schedule(new e5g(d4bVar, (byte) 0), iz8Var.a, TimeUnit.MILLISECONDS);
        }
        this.q = a;
        ArrayList arrayList = new ArrayList();
        sn4 listIterator = a.b.listIterator(0);
        while (listIterator.hasNext()) {
            jv3 jv3Var3 = (jv3) listIterator.next();
            ArrayList arrayList2 = new ArrayList();
            sn4 listIterator2 = jv3Var3.a.listIterator(0);
            while (listIterator2.hasNext()) {
                iv3 iv3Var2 = (iv3) listIterator2.next();
                d7i.q(iv3Var2.h.isEmpty());
                hv3 a2 = iv3Var2.a();
                a2.h = xp5.q(xp5.u(new i0f((byte) 1)));
                arrayList2.add(new iv3(a2));
            }
            d7i.f(!arrayList2.isEmpty());
            jq5 jq5Var2 = jv3Var3.b;
            if (jq5Var2.contains(-2)) {
                cu3 cu3Var2 = new cu3(arrayList2);
                boolean z = jv3Var3.c;
                d7i.q(((jq5) cu3Var2.c).contains(-2));
                if (z) {
                    iq5 iq5Var = new iq5(4);
                    iq5Var.g((jq5) cu3Var2.c);
                    iq5Var.f(1);
                    cu3Var2.c = iq5Var.h();
                } else {
                    jq5 jq5Var3 = (jq5) cu3Var2.c;
                    int i = jq5.c;
                    yka ykaVar = new yka(1);
                    d7i.l(jq5Var3, "set1");
                    cu3Var2.c = new gaa(jq5Var3, ykaVar, (byte) 1).c();
                }
                boolean z2 = jv3Var3.d;
                d7i.q(((jq5) cu3Var2.c).contains(-2));
                if (z2) {
                    iq5 iq5Var2 = new iq5(4);
                    iq5Var2.g((jq5) cu3Var2.c);
                    iq5Var2.f(2);
                    cu3Var2.c = iq5Var2.h();
                } else {
                    jq5 jq5Var4 = (jq5) cu3Var2.c;
                    int i2 = jq5.c;
                    yka ykaVar2 = new yka(2);
                    d7i.l(jq5Var4, "set1");
                    cu3Var2.c = new gaa(jq5Var4, ykaVar2, (byte) 1).c();
                }
                jv3Var = new jv3(cu3Var2);
            } else {
                cu3 cu3Var3 = new cu3(jq5Var2);
                ((vp5) cu3Var3.b).d(arrayList2);
                jv3Var = new jv3(cu3Var3);
            }
            arrayList.add(jv3Var);
        }
        vq2 vq2Var2 = new vq2();
        vq2Var2.b = a.b;
        vq2Var2.c = a.c;
        vq2Var2.d = a.d;
        vq2Var2.e = a.e;
        vq2Var2.f = a.f;
        d7i.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
        vq2Var2.b = xp5.q(arrayList);
        this.p = vq2Var2.a();
        this.r = str;
        o9f o9fVar = this.b;
        LogSessionId d = d();
        vq2 vq2Var3 = this.q;
        vq2Var3.getClass();
        ll2 ll2Var = new ll2(vq2Var3, this.f, rebVar, o9fVar);
        t83.d();
        Context context = this.a;
        vq2 vq2Var4 = this.p;
        vq2Var4.getClass();
        asi asiVar = this.g;
        ae3 ae3Var = this.h;
        va3 va3Var = this.i;
        da9 da9Var = this.c;
        pcb pcbVar = this.m;
        ya3 ya3Var = this.j;
        String str2 = this.r;
        str2.getClass();
        za3 za3Var = new za3(context, vq2Var4, o9fVar, asiVar, ae3Var, va3Var, da9Var, pcbVar, ll2Var, rebVar, d, false, ya3Var, str2);
        this.o = za3Var;
        String str3 = za3Var.n;
        ya3 ya3Var2 = za3Var.m;
        ya3 ya3Var3 = za3Var.p;
        x9f x9fVar = new x9f(za3Var.a, za3Var.b, za3Var.c, za3Var.d, za3Var.e, za3Var.f, za3Var.g, new el7(str3, ya3Var2, ya3Var3, 0, null), ya3Var3, za3Var.i, za3Var.j, 0L, za3Var.k, za3Var.l);
        za3Var.q = x9fVar;
        x9fVar.e();
        x9fVar.i.j(1);
        synchronized (x9fVar.q) {
            x9fVar.z = 1;
            x9fVar.A = 0;
        }
        String str4 = ojf.a;
        t83.b();
    }
}
