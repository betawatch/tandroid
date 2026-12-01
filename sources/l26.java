// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class l26 implements j26 {
    public final b8f a;
    public final h8f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final dre f;

    public l26(nge ngeVar, b8f b8fVar, Executor executor) {
        this.a = b8fVar;
        this.c = executor;
        this.d = new AtomicReference(ngeVar);
        ngeVar.getClass();
        this.f = dre.b;
        this.b = new h8f(vj7.c().b(), (byte) 0);
    }

    public static final uqe e() {
        u3e u3eVar = new u3e();
        u3eVar.a = Float.valueOf(-1.0f);
        return new uqe(u3eVar);
    }

    @Override // fy7
    public final ha4[] a() {
        return this.f == dre.b ? gy7.a : new ha4[]{gy7.b};
    }

    public final Task c(final String str) {
        w1f.i(str, "Text can not be null");
        final nge ngeVar = (nge) this.d.get();
        w1f.j("LanguageIdentification has been closed", ngeVar != null);
        final boolean z = !ngeVar.c.get();
        return ngeVar.a(this.c, new Callable() { // from class: r3e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                l26 l26Var = l26.this;
                nge ngeVar2 = ngeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = ngeVar2.e(str2.substring(0, Math.min(str2.length(), nr7.d3)));
                    jge jgeVar = new jge();
                    ot5 ot5Var = new ot5();
                    ot5Var.a = e;
                    jgeVar.a = new nwe(ot5Var);
                    l26Var.d(elapsedRealtime, z2, new qxe(jgeVar), jre.b);
                    return e;
                } catch (RuntimeException e2) {
                    l26Var.d(elapsedRealtime, z2, null, jre.c);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override // j26, java.io.Closeable, java.lang.AutoCloseable
    @lw7(b66.ON_DESTROY)
    public void close() {
        nge ngeVar = (nge) this.d.getAndSet(null);
        if (ngeVar == null) {
            return;
        }
        this.e.cancel();
        ngeVar.d(this.c);
        rda rdaVar = new rda();
        rdaVar.c = this.f;
        mxd mxdVar = new mxd((byte) 7);
        mxdVar.c = e();
        rdaVar.d = new qye(mxdVar);
        px pxVar = new px(rdaVar, 1);
        b8f b8fVar = this.a;
        Task task = b8fVar.e;
        nsb.c(1, new rd1(b8fVar, pxVar, rre.d, task.isSuccessful() ? (String) task.getResult() : y56.c.a(b8fVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, qxe qxeVar, jre jreVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        b8f b8fVar = this.a;
        rre rreVar = rre.b;
        b8fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = b8fVar.i;
        if (hashMap.get(rreVar) == null || elapsedRealtime2 - ((Long) hashMap.get(rreVar)).longValue() > 30000) {
            hashMap.put(rreVar, Long.valueOf(elapsedRealtime2));
            mxd mxdVar = new mxd((byte) 7);
            mxdVar.c = e();
            mxd mxdVar2 = new mxd((byte) 6);
            mxdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mxdVar2.d = Boolean.valueOf(z);
            mxdVar2.c = jreVar;
            mxdVar.b = new rpe(mxdVar2);
            if (qxeVar != null) {
                mxdVar.d = qxeVar;
            }
            rda rdaVar = new rda();
            rdaVar.c = this.f;
            rdaVar.d = new qye(mxdVar);
            px pxVar = new px(rdaVar, 0);
            Task task = b8fVar.e;
            nsb.c(1, new rd1(b8fVar, pxVar, rreVar, task.isSuccessful() ? (String) task.getResult() : y56.c.a(b8fVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        h8f h8fVar = this.b;
        int i = this.f == dre.b ? 24603 : 24602;
        short s = jreVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (h8fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (h8fVar.b.get() == -1 || elapsedRealtime3 - h8fVar.b.get() > 1800000) {
                h8fVar.a.i(new lpb(0, Arrays.asList(new nj7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(h8fVar, elapsedRealtime3, (byte) 10));
            }
        }
    }
}
