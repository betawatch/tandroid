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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a56 implements y46 {
    public final pbf a;
    public final wbf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final que f;

    public a56(zje zjeVar, pbf pbfVar, Executor executor) {
        this.a = pbfVar;
        this.c = executor;
        this.d = new AtomicReference(zjeVar);
        zjeVar.getClass();
        this.f = que.b;
        this.b = new wbf(mm7.c().b(), (byte) 0);
    }

    public static final hue e() {
        cke ckeVar = new cke();
        ckeVar.a = Float.valueOf(-1.0f);
        return new hue(ckeVar);
    }

    @Override // q18
    public final ib4[] a() {
        return this.f == que.b ? r18.a : new ib4[]{r18.b};
    }

    public final Task c(final String str) {
        o5f.i(str, "Text can not be null");
        final zje zjeVar = (zje) this.d.get();
        o5f.j("LanguageIdentification has been closed", zjeVar != null);
        final boolean z = !((AtomicBoolean) zjeVar.c).get();
        return zjeVar.a(this.c, new Callable() { // from class: f7e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a56 a56Var = a56.this;
                zje zjeVar2 = zjeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = zjeVar2.h(str2.substring(0, Math.min(str2.length(), dv7.d3)));
                    ehd ehdVar = new ehd((byte) 9);
                    e26 e26Var = new e26((byte) 2);
                    e26Var.b = h;
                    ehdVar.b = new a0f(e26Var);
                    a56Var.d(elapsedRealtime, z2, new d1f(ehdVar), wue.b);
                    return h;
                } catch (RuntimeException e) {
                    a56Var.d(elapsedRealtime, z2, null, wue.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // y46, java.io.Closeable, java.lang.AutoCloseable
    @xz7(r86.ON_DESTROY)
    public void close() {
        zje zjeVar = (zje) this.d.getAndSet(null);
        if (zjeVar == null) {
            return;
        }
        this.e.cancel();
        zjeVar.g(this.c);
        t7d t7dVar = new t7d();
        t7dVar.c = this.f;
        z0e z0eVar = new z0e((byte) 7);
        z0eVar.c = e();
        t7dVar.d = new d2f(z0eVar);
        oy oyVar = new oy(t7dVar, 1);
        pbf pbfVar = this.a;
        Task task = pbfVar.e;
        kwb.c(1, new oe1(pbfVar, oyVar, eve.d, task.isSuccessful() ? (String) task.getResult() : o86.c.a(pbfVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, d1f d1fVar, wue wueVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        pbf pbfVar = this.a;
        eve eveVar = eve.b;
        pbfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = pbfVar.i;
        if (hashMap.get(eveVar) == null || elapsedRealtime2 - ((Long) hashMap.get(eveVar)).longValue() > 30000) {
            hashMap.put(eveVar, Long.valueOf(elapsedRealtime2));
            z0e z0eVar = new z0e((byte) 7);
            z0eVar.c = e();
            z0e z0eVar2 = new z0e((byte) 6);
            z0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            z0eVar2.d = Boolean.valueOf(z);
            z0eVar2.c = wueVar;
            z0eVar.b = new ete(z0eVar2);
            if (d1fVar != null) {
                z0eVar.d = d1fVar;
            }
            t7d t7dVar = new t7d();
            t7dVar.c = this.f;
            t7dVar.d = new d2f(z0eVar);
            oy oyVar = new oy(t7dVar, 0);
            Task task = pbfVar.e;
            kwb.c(1, new oe1(pbfVar, oyVar, eveVar, task.isSuccessful() ? (String) task.getResult() : o86.c.a(pbfVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        wbf wbfVar = this.b;
        int i = this.f == que.b ? 24603 : 24602;
        short s = wueVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (wbfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (wbfVar.b.get() == -1 || elapsedRealtime3 - wbfVar.b.get() > 1800000) {
                wbfVar.a.i(new wsb(0, Arrays.asList(new em7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new xi2(wbfVar, elapsedRealtime3, (byte) 10));
            }
        }
    }
}
