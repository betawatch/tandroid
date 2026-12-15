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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class t56 implements r56 {
    public final zcf a;
    public final gdf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final bwe f;

    public t56(lle lleVar, zcf zcfVar, Executor executor) {
        this.a = zcfVar;
        this.c = executor;
        this.d = new AtomicReference(lleVar);
        lleVar.getClass();
        this.f = bwe.b;
        this.b = new gdf(wm7.c().b(), (byte) 0);
    }

    public static final sve e() {
        c1e c1eVar = new c1e();
        c1eVar.a = Float.valueOf(-1.0f);
        return new sve(c1eVar);
    }

    @Override // h28
    public final vb4[] a() {
        return this.f == bwe.b ? i28.a : new vb4[]{i28.b};
    }

    public final Task c(final String str) {
        z6f.i(str, "Text can not be null");
        final lle lleVar = (lle) this.d.get();
        z6f.j("LanguageIdentification has been closed", lleVar != null);
        final boolean z = !((AtomicBoolean) lleVar.c).get();
        return lleVar.a(this.c, new Callable() { // from class: q8e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                t56 t56Var = t56.this;
                lle lleVar2 = lleVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = lleVar2.h(str2.substring(0, Math.min(str2.length(), ov7.d3)));
                    hle hleVar = new hle();
                    cw2 cw2Var = new cw2();
                    cw2Var.a = h;
                    hleVar.a = new k1f(cw2Var);
                    t56Var.d(elapsedRealtime, z2, new n2f(hleVar), hwe.b);
                    return h;
                } catch (RuntimeException e) {
                    t56Var.d(elapsedRealtime, z2, null, hwe.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // r56, java.io.Closeable, java.lang.AutoCloseable
    @j08(l96.ON_DESTROY)
    public void close() {
        lle lleVar = (lle) this.d.getAndSet(null);
        if (lleVar == null) {
            return;
        }
        this.e.cancel();
        lleVar.g(this.c);
        f9d f9dVar = new f9d();
        f9dVar.c = this.f;
        pxd pxdVar = new pxd((byte) 9);
        pxdVar.c = e();
        f9dVar.d = new n3f(pxdVar);
        oy oyVar = new oy(f9dVar, 1);
        zcf zcfVar = this.a;
        Task task = zcfVar.e;
        c4c.c(1, new re1(zcfVar, oyVar, pwe.d, task.isSuccessful() ? (String) task.getResult() : i96.c.a(zcfVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, n2f n2fVar, hwe hweVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        zcf zcfVar = this.a;
        pwe pweVar = pwe.b;
        zcfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = zcfVar.i;
        if (hashMap.get(pweVar) == null || elapsedRealtime2 - ((Long) hashMap.get(pweVar)).longValue() > 30000) {
            hashMap.put(pweVar, Long.valueOf(elapsedRealtime2));
            pxd pxdVar = new pxd((byte) 9);
            pxdVar.c = e();
            pxd pxdVar2 = new pxd((byte) 8);
            pxdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            pxdVar2.d = Boolean.valueOf(z);
            pxdVar2.c = hweVar;
            pxdVar.b = new pue(pxdVar2);
            if (n2fVar != null) {
                pxdVar.d = n2fVar;
            }
            f9d f9dVar = new f9d();
            f9dVar.c = this.f;
            f9dVar.d = new n3f(pxdVar);
            oy oyVar = new oy(f9dVar, 0);
            Task task = zcfVar.e;
            c4c.c(1, new re1(zcfVar, oyVar, pweVar, task.isSuccessful() ? (String) task.getResult() : i96.c.a(zcfVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        gdf gdfVar = this.b;
        int i = this.f == bwe.b ? 24603 : 24602;
        short s = hweVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (gdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (gdfVar.b.get() == -1 || elapsedRealtime3 - gdfVar.b.get() > 1800000) {
                gdfVar.a.i(new fub(0, Arrays.asList(new om7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(gdfVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
