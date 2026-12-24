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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class k66 implements i66 {
    public final vgf a;
    public final bhf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final xze f;

    public k66(hpe hpeVar, vgf vgfVar, Executor executor) {
        this.a = vgfVar;
        this.c = executor;
        this.d = new AtomicReference(hpeVar);
        hpeVar.getClass();
        this.f = xze.b;
        this.b = new bhf(eo7.c().b(), (byte) 0);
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
        xcdVar.d = new j7f(b0eVar);
        oy oyVar = new oy(xcdVar, 1);
        vgf vgfVar = this.a;
        Task task = vgfVar.e;
        m0c.c(1, new ne1(vgfVar, oyVar, l0f.d, task.isSuccessful() ? (String) task.getResult() : z96.c.a(vgfVar.g), (byte) 3));
    }

    public final Task d(final String str) {
        raf.i(str, "Text can not be null");
        final hpe hpeVar = (hpe) this.d.get();
        raf.j("LanguageIdentification has been closed", hpeVar != null);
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
                    yfeVar.a = new g5f(o36Var);
                    k66Var.e(elapsedRealtime, z2, new j6f(yfeVar), d0f.b);
                    return h;
                } catch (RuntimeException e) {
                    k66Var.e(elapsedRealtime, z2, null, d0f.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    public final void e(long j, boolean z, j6f j6fVar, d0f d0fVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        vgf vgfVar = this.a;
        l0f l0fVar = l0f.b;
        vgfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = vgfVar.i;
        if (hashMap.get(l0fVar) == null || elapsedRealtime2 - ((Long) hashMap.get(l0fVar)).longValue() > 30000) {
            hashMap.put(l0fVar, Long.valueOf(elapsedRealtime2));
            b0e b0eVar = new b0e((byte) 10);
            b0eVar.c = f();
            b0e b0eVar2 = new b0e((byte) 9);
            b0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            b0eVar2.d = Boolean.valueOf(z);
            b0eVar2.c = d0fVar;
            b0eVar.b = new lye(b0eVar2);
            if (j6fVar != null) {
                b0eVar.d = j6fVar;
            }
            xcd xcdVar = new xcd();
            xcdVar.c = this.f;
            xcdVar.d = new j7f(b0eVar);
            oy oyVar = new oy(xcdVar, 0);
            Task task = vgfVar.e;
            m0c.c(1, new ne1(vgfVar, oyVar, l0fVar, task.isSuccessful() ? (String) task.getResult() : z96.c.a(vgfVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        bhf bhfVar = this.b;
        int i = this.f == xze.b ? 24603 : 24602;
        short s = d0fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (bhfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (bhfVar.b.get() == -1 || elapsedRealtime3 - bhfVar.b.get() > 1800000) {
                bhfVar.a.i(new wwb(0, Arrays.asList(new wn7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(bhfVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
