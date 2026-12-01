// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class k26 implements i26 {
    public final c8f a;
    public final i8f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final ere f;

    public k26(oge ogeVar, c8f c8fVar, Executor executor) {
        this.a = c8fVar;
        this.c = executor;
        this.d = new AtomicReference(ogeVar);
        ogeVar.getClass();
        this.f = ere.b;
        this.b = new i8f(vj7.c().b(), (byte) 0);
    }

    public static final vqe e() {
        v3e v3eVar = new v3e();
        v3eVar.a = Float.valueOf(-1.0f);
        return new vqe(v3eVar);
    }

    @Override // gy7
    public final ga4[] a() {
        return this.f == ere.b ? hy7.a : new ga4[]{hy7.b};
    }

    public final Task c(final String str) {
        x1f.i(str, "Text can not be null");
        final oge ogeVar = (oge) this.d.get();
        x1f.j("LanguageIdentification has been closed", ogeVar != null);
        final boolean z = !ogeVar.c.get();
        return ogeVar.a(this.c, new Callable() { // from class: s3e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                k26 k26Var = k26.this;
                oge ogeVar2 = ogeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = ogeVar2.e(str2.substring(0, Math.min(str2.length(), or7.d3)));
                    kge kgeVar = new kge();
                    nt5 nt5Var = new nt5();
                    nt5Var.a = e;
                    kgeVar.a = new owe(nt5Var);
                    k26Var.d(elapsedRealtime, z2, new rxe(kgeVar), kre.b);
                    return e;
                } catch (RuntimeException e2) {
                    k26Var.d(elapsedRealtime, z2, null, kre.c);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override // i26, java.io.Closeable, java.lang.AutoCloseable
    @mw7(a66.ON_DESTROY)
    public void close() {
        oge ogeVar = (oge) this.d.getAndSet(null);
        if (ogeVar == null) {
            return;
        }
        this.e.cancel();
        ogeVar.d(this.c);
        sda sdaVar = new sda();
        sdaVar.c = this.f;
        nxd nxdVar = new nxd((byte) 7);
        nxdVar.c = e();
        sdaVar.d = new rye(nxdVar);
        px pxVar = new px(sdaVar, 1);
        c8f c8fVar = this.a;
        Task task = c8fVar.e;
        psb.c(1, new rd1(c8fVar, pxVar, sre.d, task.isSuccessful() ? (String) task.getResult() : x56.c.a(c8fVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, rxe rxeVar, kre kreVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        c8f c8fVar = this.a;
        sre sreVar = sre.b;
        c8fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = c8fVar.i;
        if (hashMap.get(sreVar) == null || elapsedRealtime2 - ((Long) hashMap.get(sreVar)).longValue() > 30000) {
            hashMap.put(sreVar, Long.valueOf(elapsedRealtime2));
            nxd nxdVar = new nxd((byte) 7);
            nxdVar.c = e();
            nxd nxdVar2 = new nxd((byte) 6);
            nxdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            nxdVar2.d = Boolean.valueOf(z);
            nxdVar2.c = kreVar;
            nxdVar.b = new spe(nxdVar2);
            if (rxeVar != null) {
                nxdVar.d = rxeVar;
            }
            sda sdaVar = new sda();
            sdaVar.c = this.f;
            sdaVar.d = new rye(nxdVar);
            px pxVar = new px(sdaVar, 0);
            Task task = c8fVar.e;
            psb.c(1, new rd1(c8fVar, pxVar, sreVar, task.isSuccessful() ? (String) task.getResult() : x56.c.a(c8fVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        i8f i8fVar = this.b;
        int i = this.f == ere.b ? 24603 : 24602;
        short s = kreVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (i8fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (i8fVar.b.get() == -1 || elapsedRealtime3 - i8fVar.b.get() > 1800000) {
                i8fVar.a.i(new npb(0, Arrays.asList(new nj7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(i8fVar, elapsedRealtime3, (byte) 10));
            }
        }
    }
}
