// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k06 implements i06 {
    public final g5f a;
    public final n5f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final joe f;

    public k06(qde qdeVar, g5f g5fVar, Executor executor) {
        this.a = g5fVar;
        this.c = executor;
        this.d = new AtomicReference(qdeVar);
        qdeVar.getClass();
        this.f = joe.b;
        this.b = new n5f(rh7.c().b(), (byte) 0);
    }

    public static final aoe e() {
        ude udeVar = new ude();
        udeVar.a = Float.valueOf(-1.0f);
        return new aoe(udeVar);
    }

    @Override // uv7
    public final j94[] a() {
        return this.f == joe.b ? vv7.a : new j94[]{vv7.b};
    }

    public final Task c(final String str) {
        vye.i(str, "Text can not be null");
        final qde qdeVar = (qde) this.d.get();
        vye.j("LanguageIdentification has been closed", qdeVar != null);
        final boolean z = !qdeVar.c.get();
        return qdeVar.a(this.c, new Callable() { // from class: w0e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                k06 k06Var = k06.this;
                qde qdeVar2 = qdeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = qdeVar2.e(str2.substring(0, Math.min(str2.length(), ep7.d3)));
                    ltd ltdVar = new ltd();
                    bd3 bd3Var = new bd3();
                    bd3Var.a = e;
                    ltdVar.a = new ste(bd3Var);
                    k06Var.d(elapsedRealtime, z2, new vue(ltdVar), poe.b);
                    return e;
                } catch (RuntimeException e2) {
                    k06Var.d(elapsedRealtime, z2, null, poe.c);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override // i06, java.io.Closeable, java.lang.AutoCloseable
    @zt7(a46.ON_DESTROY)
    public void close() {
        qde qdeVar = (qde) this.d.getAndSet(null);
        if (qdeVar == null) {
            return;
        }
        this.e.cancel();
        qdeVar.d(this.c);
        hba hbaVar = new hba();
        hbaVar.c = this.f;
        ewd ewdVar = new ewd((byte) 6);
        ewdVar.c = e();
        hbaVar.d = new vve(ewdVar);
        qx qxVar = new qx(hbaVar, 1);
        g5f g5fVar = this.a;
        Task task = g5fVar.e;
        mqb.c(1, new fd1(g5fVar, qxVar, xoe.d, task.isSuccessful() ? (String) task.getResult() : x36.c.a(g5fVar.g), (byte) 2));
    }

    public final void d(long j, boolean z, vue vueVar, poe poeVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        g5f g5fVar = this.a;
        xoe xoeVar = xoe.b;
        g5fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = g5fVar.i;
        if (hashMap.get(xoeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(xoeVar)).longValue() > 30000) {
            hashMap.put(xoeVar, Long.valueOf(elapsedRealtime2));
            ewd ewdVar = new ewd((byte) 6);
            ewdVar.c = e();
            ewd ewdVar2 = new ewd((byte) 5);
            ewdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ewdVar2.d = Boolean.valueOf(z);
            ewdVar2.c = poeVar;
            ewdVar.b = new xme(ewdVar2);
            if (vueVar != null) {
                ewdVar.d = vueVar;
            }
            hba hbaVar = new hba();
            hbaVar.c = this.f;
            hbaVar.d = new vve(ewdVar);
            qx qxVar = new qx(hbaVar, 0);
            Task task = g5fVar.e;
            mqb.c(1, new fd1(g5fVar, qxVar, xoeVar, task.isSuccessful() ? (String) task.getResult() : x36.c.a(g5fVar.g), (byte) 2));
        }
        long currentTimeMillis = System.currentTimeMillis();
        n5f n5fVar = this.b;
        int i = this.f == joe.b ? 24603 : 24602;
        short s = poeVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (n5fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (n5fVar.b.get() == -1 || elapsedRealtime3 - n5fVar.b.get() > 1800000) {
                n5fVar.a.i(new xmb(0, Arrays.asList(new jh7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new hh2(n5fVar, elapsedRealtime3, (byte) 10));
            }
        }
    }
}
