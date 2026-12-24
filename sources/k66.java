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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class k66 implements i66 {
    public final wgf a;
    public final chf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final xze f;

    public k66(hpe hpeVar, wgf wgfVar, Executor executor) {
        this.a = wgfVar;
        this.c = executor;
        this.d = new AtomicReference(hpeVar);
        hpeVar.getClass();
        this.f = xze.b;
        this.b = new chf(eo7.c().b(), (byte) 0);
    }

    public static final oze f() {
        oq9 oq9Var = new oq9((byte) 26);
        oq9Var.b = Float.valueOf(-1.0f);
        return new oze(oq9Var);
    }

    @Override // b48
    public final vb4[] a() {
        return this.f == xze.b ? c48.a : new vb4[]{c48.b};
    }

    @Override // i66, java.io.Closeable, java.lang.AutoCloseable
    @c28(ca6.ON_DESTROY)
    public void close() {
        hpe hpeVar = (hpe) this.d.getAndSet(null);
        if (hpeVar == null) {
            return;
        }
        this.e.cancel();
        hpeVar.g(this.c);
        xcd xcdVar = new xcd();
        xcdVar.c = this.f;
        b0e b0eVar = new b0e((byte) 10);
        b0eVar.c = f();
        xcdVar.d = new k7f(b0eVar);
        oy oyVar = new oy(xcdVar, 1);
        wgf wgfVar = this.a;
        Task task = wgfVar.e;
        m0c.c(1, new ne1(wgfVar, oyVar, l0f.d, task.isSuccessful() ? (String) task.getResult() : z96.c.a(wgfVar.g), (byte) 3));
    }

    public final Task d(final String str) {
        saf.i(str, "Text can not be null");
        final hpe hpeVar = (hpe) this.d.get();
        saf.j("LanguageIdentification has been closed", hpeVar != null);
        final boolean z = !((AtomicBoolean) hpeVar.c).get();
        return hpeVar.a(this.c, new Callable() { // from class: mce
            @Override // java.util.concurrent.Callable
            public final Object call() {
                k66 k66Var = k66.this;
                hpe hpeVar2 = hpeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = hpeVar2.h(str2.substring(0, Math.min(str2.length(), xw7.d3)));
                    yfe yfeVar = new yfe();
                    o36 o36Var = new o36((byte) 2);
                    o36Var.b = h;
                    yfeVar.a = new h5f(o36Var);
                    k66Var.e(elapsedRealtime, z2, new k6f(yfeVar), d0f.b);
                    return h;
                } catch (RuntimeException e) {
                    k66Var.e(elapsedRealtime, z2, null, d0f.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    public final void e(long j, boolean z, k6f k6fVar, d0f d0fVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        wgf wgfVar = this.a;
        l0f l0fVar = l0f.b;
        wgfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = wgfVar.i;
        if (hashMap.get(l0fVar) == null || elapsedRealtime2 - ((Long) hashMap.get(l0fVar)).longValue() > 30000) {
            hashMap.put(l0fVar, Long.valueOf(elapsedRealtime2));
            b0e b0eVar = new b0e((byte) 10);
            b0eVar.c = f();
            b0e b0eVar2 = new b0e((byte) 9);
            b0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            b0eVar2.d = Boolean.valueOf(z);
            b0eVar2.c = d0fVar;
            b0eVar.b = new lye(b0eVar2);
            if (k6fVar != null) {
                b0eVar.d = k6fVar;
            }
            xcd xcdVar = new xcd();
            xcdVar.c = this.f;
            xcdVar.d = new k7f(b0eVar);
            oy oyVar = new oy(xcdVar, 0);
            Task task = wgfVar.e;
            m0c.c(1, new ne1(wgfVar, oyVar, l0fVar, task.isSuccessful() ? (String) task.getResult() : z96.c.a(wgfVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        chf chfVar = this.b;
        int i = this.f == xze.b ? 24603 : 24602;
        short s = d0fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (chfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (chfVar.b.get() == -1 || elapsedRealtime3 - chfVar.b.get() > 1800000) {
                chfVar.a.i(new wwb(0, Arrays.asList(new wn7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(chfVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
