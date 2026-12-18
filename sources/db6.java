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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class db6 implements bb6 {
    public final tnf a;
    public final aof b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final w6f f;

    public db6(fwe fweVar, tnf tnfVar, Executor executor) {
        this.a = tnfVar;
        this.c = executor;
        this.d = new AtomicReference(fweVar);
        fweVar.getClass();
        this.f = w6f.b;
        this.b = new aof(ts7.c().b(), (byte) 0);
    }

    public static final n6f e() {
        hue hueVar = new hue();
        hueVar.a = Float.valueOf(-1.0f);
        return new n6f(hueVar);
    }

    @Override // z88
    public final lf4[] a() {
        return this.f == w6f.b ? a98.a : new lf4[]{a98.b};
    }

    public final Task c(final String str) {
        mif.i(str, "Text can not be null");
        final fwe fweVar = (fwe) this.d.get();
        mif.j("LanguageIdentification has been closed", fweVar != null);
        final boolean z = !((AtomicBoolean) fweVar.c).get();
        return fweVar.a(this.c, new Callable() { // from class: kje
            @Override // java.util.concurrent.Callable
            public final Object call() {
                db6 db6Var = db6.this;
                fwe fweVar2 = fweVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String u = fweVar2.u(str2.substring(0, Math.min(str2.length(), v18.d3)));
                    grd grdVar = new grd((byte) 11);
                    cv3 cv3Var = new cv3((byte) 4);
                    cv3Var.b = u;
                    grdVar.b = new fcf(cv3Var);
                    db6Var.d(elapsedRealtime, z2, new idf(grdVar), c7f.b);
                    return u;
                } catch (RuntimeException e) {
                    db6Var.d(elapsedRealtime, z2, null, c7f.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // bb6, java.io.Closeable, java.lang.AutoCloseable
    @z68(ue6.ON_DESTROY)
    public void close() {
        fwe fweVar = (fwe) this.d.getAndSet(null);
        if (fweVar == null) {
            return;
        }
        this.e.cancel();
        fweVar.t(this.c);
        zjd zjdVar = new zjd((byte) 21, false);
        zjdVar.d = this.f;
        r2e r2eVar = new r2e((byte) 13);
        r2eVar.c = e();
        zjdVar.e = new ief(r2eVar);
        ty tyVar = new ty(zjdVar, 1);
        tnf tnfVar = this.a;
        Task task = tnfVar.e;
        mke.a(1, new if1(tnfVar, tyVar, k7f.d, task.isSuccessful() ? (String) task.getResult() : re6.c.a(tnfVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, idf idfVar, c7f c7fVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        tnf tnfVar = this.a;
        k7f k7fVar = k7f.b;
        tnfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = tnfVar.i;
        byte b = 13;
        boolean z2 = false;
        if (hashMap.get(k7fVar) == null || elapsedRealtime2 - ((Long) hashMap.get(k7fVar)).longValue() > 30000) {
            hashMap.put(k7fVar, Long.valueOf(elapsedRealtime2));
            r2e r2eVar = new r2e((byte) 13);
            r2eVar.c = e();
            r2e r2eVar2 = new r2e((byte) 12);
            r2eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            r2eVar2.d = Boolean.valueOf(z);
            r2eVar2.c = c7fVar;
            r2eVar.b = new k5f(r2eVar2);
            if (idfVar != null) {
                r2eVar.d = idfVar;
            }
            zjd zjdVar = new zjd((byte) 21, z2);
            zjdVar.d = this.f;
            zjdVar.e = new ief(r2eVar);
            ty tyVar = new ty(zjdVar, 0);
            Task task = tnfVar.e;
            mke.a(1, new if1(tnfVar, tyVar, k7fVar, task.isSuccessful() ? (String) task.getResult() : re6.c.a(tnfVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        aof aofVar = this.b;
        int i = this.f == w6f.b ? 24603 : 24602;
        short s = c7fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (aofVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (aofVar.b.get() == -1 || elapsedRealtime3 - aofVar.b.get() > 1800000) {
                aofVar.a.i(new p2c(0, Arrays.asList(new ls7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new mk2(aofVar, elapsedRealtime3, b));
            }
        }
    }
}
