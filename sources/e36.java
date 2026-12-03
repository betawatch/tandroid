// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class e36 implements c36 {
    public final b9f a;
    public final h9f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final cse f;

    public e36(lhe lheVar, b9f b9fVar, Executor executor) {
        this.a = b9fVar;
        this.c = executor;
        this.d = new AtomicReference(lheVar);
        lheVar.getClass();
        this.f = cse.b;
        this.b = new h9f(ok7.c().b(), (byte) 0);
    }

    public static final tre e() {
        wed wedVar = new wed();
        wedVar.b = Float.valueOf(-1.0f);
        return new tre(wedVar);
    }

    @Override // vy7
    public final ab4[] a() {
        return this.f == cse.b ? wy7.a : new ab4[]{wy7.b};
    }

    public final Task c(final String str) {
        u2f.i(str, "Text can not be null");
        final lhe lheVar = (lhe) this.d.get();
        u2f.j("LanguageIdentification has been closed", lheVar != null);
        final boolean z = !((AtomicBoolean) lheVar.c).get();
        return lheVar.a(this.c, new Callable() { // from class: r4e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                e36 e36Var = e36.this;
                lhe lheVar2 = lheVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = lheVar2.h(str2.substring(0, Math.min(str2.length(), ds7.d3)));
                    gxd gxdVar = new gxd();
                    re3 re3Var = new re3();
                    re3Var.a = h;
                    gxdVar.a = new lxe(re3Var);
                    e36Var.d(elapsedRealtime, z2, new oye(gxdVar), ise.b);
                    return h;
                } catch (RuntimeException e) {
                    e36Var.d(elapsedRealtime, z2, null, ise.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // c36, java.io.Closeable, java.lang.AutoCloseable
    @bx7(u66.ON_DESTROY)
    public void close() {
        lhe lheVar = (lhe) this.d.getAndSet(null);
        if (lheVar == null) {
            return;
        }
        this.e.cancel();
        lheVar.g(this.c);
        gea geaVar = new gea();
        geaVar.c = this.f;
        myd mydVar = new myd((byte) 7);
        mydVar.c = e();
        geaVar.d = new oze(mydVar);
        dy dyVar = new dy(geaVar, 1);
        b9f b9fVar = this.a;
        Task task = b9fVar.e;
        ttb.c(1, new de1(b9fVar, dyVar, qse.d, task.isSuccessful() ? (String) task.getResult() : r66.c.a(b9fVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, oye oyeVar, ise iseVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        b9f b9fVar = this.a;
        qse qseVar = qse.b;
        b9fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = b9fVar.i;
        if (hashMap.get(qseVar) == null || elapsedRealtime2 - ((Long) hashMap.get(qseVar)).longValue() > 30000) {
            hashMap.put(qseVar, Long.valueOf(elapsedRealtime2));
            myd mydVar = new myd((byte) 7);
            mydVar.c = e();
            myd mydVar2 = new myd((byte) 6);
            mydVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mydVar2.d = Boolean.valueOf(z);
            mydVar2.c = iseVar;
            mydVar.b = new qqe(mydVar2);
            if (oyeVar != null) {
                mydVar.d = oyeVar;
            }
            gea geaVar = new gea();
            geaVar.c = this.f;
            geaVar.d = new oze(mydVar);
            dy dyVar = new dy(geaVar, 0);
            Task task = b9fVar.e;
            ttb.c(1, new de1(b9fVar, dyVar, qseVar, task.isSuccessful() ? (String) task.getResult() : r66.c.a(b9fVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        h9f h9fVar = this.b;
        int i = this.f == cse.b ? 24603 : 24602;
        short s = iseVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (h9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (h9fVar.b.get() == -1 || elapsedRealtime3 - h9fVar.b.get() > 1800000) {
                h9fVar.a.i(new fqb(0, Arrays.asList(new gk7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(h9fVar, elapsedRealtime3, (byte) 10));
            }
        }
    }
}
