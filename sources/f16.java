// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f16 implements d16 {
    public final s5f a;
    public final z5f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final voe f;

    public f16(eee eeeVar, s5f s5fVar, Executor executor) {
        this.a = s5fVar;
        this.c = executor;
        this.d = new AtomicReference(eeeVar);
        eeeVar.getClass();
        this.f = voe.b;
        this.b = new z5f(ni7.c().b(), (byte) 0);
    }

    public static final moe e() {
        obd obdVar = new obd();
        obdVar.b = Float.valueOf(-1.0f);
        return new moe(obdVar);
    }

    @Override // dw7
    public final da4[] a() {
        return this.f == voe.b ? ew7.a : new da4[]{ew7.b};
    }

    public final Task c(final String str) {
        hze.i(str, "Text can not be null");
        final eee eeeVar = (eee) this.d.get();
        hze.j("LanguageIdentification has been closed", eeeVar != null);
        final boolean z = !eeeVar.c.get();
        return eeeVar.a(this.c, new Callable() { // from class: j1e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                f16 f16Var = f16.this;
                eee eeeVar2 = eeeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = eeeVar2.e(str2.substring(0, Math.min(str2.length(), op7.d3)));
                    zee zeeVar = new zee();
                    ru2 ru2Var = new ru2();
                    ru2Var.a = e;
                    zeeVar.a = new eue(ru2Var);
                    f16Var.d(elapsedRealtime, z2, new hve(zeeVar), bpe.b);
                    return e;
                } catch (RuntimeException e2) {
                    f16Var.d(elapsedRealtime, z2, null, bpe.c);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override // d16, java.io.Closeable, java.lang.AutoCloseable
    @ju7(v46.ON_DESTROY)
    public void close() {
        eee eeeVar = (eee) this.d.getAndSet(null);
        if (eeeVar == null) {
            return;
        }
        this.e.cancel();
        eeeVar.d(this.c);
        nba nbaVar = new nba();
        nbaVar.c = this.f;
        dvd dvdVar = new dvd((byte) 7);
        dvdVar.c = e();
        nbaVar.d = new hwe(dvdVar);
        ry ryVar = new ry(nbaVar, 1);
        s5f s5fVar = this.a;
        Task task = s5fVar.e;
        yqb.c(1, new ee1(s5fVar, ryVar, jpe.d, task.isSuccessful() ? (String) task.getResult() : s46.c.a(s5fVar.g), (byte) 2));
    }

    public final void d(long j, boolean z, hve hveVar, bpe bpeVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        s5f s5fVar = this.a;
        jpe jpeVar = jpe.b;
        s5fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = s5fVar.i;
        if (hashMap.get(jpeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(jpeVar)).longValue() > 30000) {
            hashMap.put(jpeVar, Long.valueOf(elapsedRealtime2));
            dvd dvdVar = new dvd((byte) 7);
            dvdVar.c = e();
            dvd dvdVar2 = new dvd((byte) 6);
            dvdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            dvdVar2.d = Boolean.valueOf(z);
            dvdVar2.c = bpeVar;
            dvdVar.b = new jne(dvdVar2);
            if (hveVar != null) {
                dvdVar.d = hveVar;
            }
            nba nbaVar = new nba();
            nbaVar.c = this.f;
            nbaVar.d = new hwe(dvdVar);
            ry ryVar = new ry(nbaVar, 0);
            Task task = s5fVar.e;
            yqb.c(1, new ee1(s5fVar, ryVar, jpeVar, task.isSuccessful() ? (String) task.getResult() : s46.c.a(s5fVar.g), (byte) 2));
        }
        long currentTimeMillis = System.currentTimeMillis();
        z5f z5fVar = this.b;
        int i = this.f == voe.b ? 24603 : 24602;
        short s = bpeVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (z5fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (z5fVar.b.get() == -1 || elapsedRealtime3 - z5fVar.b.get() > 1800000) {
                z5fVar.a.i(new jnb(0, Arrays.asList(new fi7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new gi2(z5fVar, elapsedRealtime3, (byte) 9));
            }
        }
    }
}
