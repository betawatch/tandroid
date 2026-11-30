// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class n16 implements l16 {
    public final z6f a;
    public final f7f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final bqe f;

    public n16(kfe kfeVar, z6f z6fVar, Executor executor) {
        this.a = z6fVar;
        this.c = executor;
        this.d = new AtomicReference(kfeVar);
        kfeVar.getClass();
        this.f = bqe.b;
        this.b = new f7f(ui7.c().b(), (byte) 0);
    }

    public static final spe e() {
        ucd ucdVar = new ucd();
        ucdVar.b = Float.valueOf(-1.0f);
        return new spe(ucdVar);
    }

    @Override // bx7
    public final l94[] a() {
        return this.f == bqe.b ? cx7.a : new l94[]{cx7.b};
    }

    public final Task c(final String str) {
        r0f.i(str, "Text can not be null");
        final kfe kfeVar = (kfe) this.d.get();
        r0f.j("LanguageIdentification has been closed", kfeVar != null);
        final boolean z = !kfeVar.c.get();
        return kfeVar.a(this.c, new Callable() { // from class: p2e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                n16 n16Var = n16.this;
                kfe kfeVar2 = kfeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = kfeVar2.e(str2.substring(0, Math.min(str2.length(), lq7.d3)));
                    fge fgeVar = new fge();
                    vt2 vt2Var = new vt2();
                    vt2Var.a = e;
                    fgeVar.a = new lve(vt2Var);
                    n16Var.d(elapsedRealtime, z2, new owe(fgeVar), hqe.b);
                    return e;
                } catch (RuntimeException e2) {
                    n16Var.d(elapsedRealtime, z2, null, hqe.c);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override // l16, java.io.Closeable, java.lang.AutoCloseable
    @hv7(d56.ON_DESTROY)
    public void close() {
        kfe kfeVar = (kfe) this.d.getAndSet(null);
        if (kfeVar == null) {
            return;
        }
        this.e.cancel();
        kfeVar.d(this.c);
        nca ncaVar = new nca();
        ncaVar.c = this.f;
        jwd jwdVar = new jwd((byte) 7);
        jwdVar.c = e();
        ncaVar.d = new oxe(jwdVar);
        qx qxVar = new qx(ncaVar, 1);
        z6f z6fVar = this.a;
        Task task = z6fVar.e;
        irb.c(1, new fd1(z6fVar, qxVar, pqe.d, task.isSuccessful() ? (String) task.getResult() : a56.c.a(z6fVar.g), (byte) 2));
    }

    public final void d(long j, boolean z, owe oweVar, hqe hqeVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        z6f z6fVar = this.a;
        pqe pqeVar = pqe.b;
        z6fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = z6fVar.i;
        if (hashMap.get(pqeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(pqeVar)).longValue() > 30000) {
            hashMap.put(pqeVar, Long.valueOf(elapsedRealtime2));
            jwd jwdVar = new jwd((byte) 7);
            jwdVar.c = e();
            jwd jwdVar2 = new jwd((byte) 6);
            jwdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            jwdVar2.d = Boolean.valueOf(z);
            jwdVar2.c = hqeVar;
            jwdVar.b = new poe(jwdVar2);
            if (oweVar != null) {
                jwdVar.d = oweVar;
            }
            nca ncaVar = new nca();
            ncaVar.c = this.f;
            ncaVar.d = new oxe(jwdVar);
            qx qxVar = new qx(ncaVar, 0);
            Task task = z6fVar.e;
            irb.c(1, new fd1(z6fVar, qxVar, pqeVar, task.isSuccessful() ? (String) task.getResult() : a56.c.a(z6fVar.g), (byte) 2));
        }
        long currentTimeMillis = System.currentTimeMillis();
        f7f f7fVar = this.b;
        int i = this.f == bqe.b ? 24603 : 24602;
        short s = hqeVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (f7fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (f7fVar.b.get() == -1 || elapsedRealtime3 - f7fVar.b.get() > 1800000) {
                f7fVar.a.i(new fob(0, Arrays.asList(new mi7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ih2(f7fVar, elapsedRealtime3, (byte) 9));
            }
        }
    }
}
