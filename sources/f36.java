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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class f36 implements d36 {
    public final c9f a;
    public final i9f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final dse f;

    public f36(mhe mheVar, c9f c9fVar, Executor executor) {
        this.a = c9fVar;
        this.c = executor;
        this.d = new AtomicReference(mheVar);
        mheVar.getClass();
        this.f = dse.b;
        this.b = new i9f(pk7.c().b(), (byte) 0);
    }

    public static final ure e() {
        xed xedVar = new xed();
        xedVar.b = Float.valueOf(-1.0f);
        return new ure(xedVar);
    }

    @Override // wy7
    public final bb4[] a() {
        return this.f == dse.b ? xy7.a : new bb4[]{xy7.b};
    }

    public final Task c(final String str) {
        v2f.i(str, "Text can not be null");
        final mhe mheVar = (mhe) this.d.get();
        v2f.j("LanguageIdentification has been closed", mheVar != null);
        final boolean z = !((AtomicBoolean) mheVar.c).get();
        return mheVar.a(this.c, new Callable() { // from class: s4e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                f36 f36Var = f36.this;
                mhe mheVar2 = mheVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = mheVar2.h(str2.substring(0, Math.min(str2.length(), es7.d3)));
                    hxd hxdVar = new hxd();
                    re3 re3Var = new re3();
                    re3Var.a = h;
                    hxdVar.a = new mxe(re3Var);
                    f36Var.d(elapsedRealtime, z2, new pye(hxdVar), jse.b);
                    return h;
                } catch (RuntimeException e) {
                    f36Var.d(elapsedRealtime, z2, null, jse.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // d36, java.io.Closeable, java.lang.AutoCloseable
    @cx7(v66.ON_DESTROY)
    public void close() {
        mhe mheVar = (mhe) this.d.getAndSet(null);
        if (mheVar == null) {
            return;
        }
        this.e.cancel();
        mheVar.g(this.c);
        hea heaVar = new hea();
        heaVar.c = this.f;
        nyd nydVar = new nyd((byte) 7);
        nydVar.c = e();
        heaVar.d = new pze(nydVar);
        dy dyVar = new dy(heaVar, 1);
        c9f c9fVar = this.a;
        Task task = c9fVar.e;
        utb.c(1, new de1(c9fVar, dyVar, rse.d, task.isSuccessful() ? (String) task.getResult() : s66.c.a(c9fVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, pye pyeVar, jse jseVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        c9f c9fVar = this.a;
        rse rseVar = rse.b;
        c9fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = c9fVar.i;
        if (hashMap.get(rseVar) == null || elapsedRealtime2 - ((Long) hashMap.get(rseVar)).longValue() > 30000) {
            hashMap.put(rseVar, Long.valueOf(elapsedRealtime2));
            nyd nydVar = new nyd((byte) 7);
            nydVar.c = e();
            nyd nydVar2 = new nyd((byte) 6);
            nydVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            nydVar2.d = Boolean.valueOf(z);
            nydVar2.c = jseVar;
            nydVar.b = new rqe(nydVar2);
            if (pyeVar != null) {
                nydVar.d = pyeVar;
            }
            hea heaVar = new hea();
            heaVar.c = this.f;
            heaVar.d = new pze(nydVar);
            dy dyVar = new dy(heaVar, 0);
            Task task = c9fVar.e;
            utb.c(1, new de1(c9fVar, dyVar, rseVar, task.isSuccessful() ? (String) task.getResult() : s66.c.a(c9fVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        i9f i9fVar = this.b;
        int i = this.f == dse.b ? 24603 : 24602;
        short s = jseVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (i9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (i9fVar.b.get() == -1 || elapsedRealtime3 - i9fVar.b.get() > 1800000) {
                i9fVar.a.i(new gqb(0, Arrays.asList(new hk7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(i9fVar, elapsedRealtime3, (byte) 10));
            }
        }
    }
}
