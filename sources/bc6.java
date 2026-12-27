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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bc6 implements zb6 {
    public final x7h a;
    public final e8h b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final arg f;

    public bc6(kgg kggVar, x7h x7hVar, Executor executor) {
        this.a = x7hVar;
        this.c = executor;
        this.d = new AtomicReference(kggVar);
        kggVar.getClass();
        this.f = arg.b;
        this.b = new e8h(nt7.c().b(), (byte) 0);
    }

    public static final rqg f() {
        cef cefVar = new cef((byte) 7);
        cefVar.b = Float.valueOf(-1.0f);
        return new rqg(cefVar);
    }

    @Override // m98
    public final hg4[] a() {
        return this.f == arg.b ? n98.a : new hg4[]{n98.b};
    }

    @Override // zb6, java.io.Closeable, java.lang.AutoCloseable
    @m78(tf6.ON_DESTROY)
    public void close() {
        kgg kggVar = (kgg) this.d.getAndSet(null);
        if (kggVar == null) {
            return;
        }
        this.e.cancel();
        kggVar.t(this.c);
        jqa jqaVar = new jqa((byte) 22, false);
        jqaVar.d = this.f;
        ymf ymfVar = new ymf((byte) 13);
        ymfVar.c = f();
        jqaVar.e = new myg(ymfVar);
        rz rzVar = new rz(jqaVar, 1);
        x7h x7hVar = this.a;
        Task task = x7hVar.e;
        vsf.a(1, new bg1(x7hVar, rzVar, org.d, task.isSuccessful() ? (String) task.getResult() : qf6.c.a(x7hVar.g), (byte) 3));
    }

    public final Task d(final String str) {
        t2h.i(str, "Text can not be null");
        final kgg kggVar = (kgg) this.d.get();
        t2h.j("LanguageIdentification has been closed", kggVar != null);
        final boolean z = !((AtomicBoolean) kggVar.c).get();
        return kggVar.a(this.c, new Callable() { // from class: r3g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                bc6 bc6Var = bc6.this;
                kgg kggVar2 = kggVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String u = kggVar2.u(str2.substring(0, Math.min(str2.length(), q28.d3)));
                    h8a h8aVar = new h8a((byte) 28, false);
                    cef cefVar = new cef((byte) 8);
                    cefVar.b = u;
                    h8aVar.b = new jwg(cefVar);
                    bc6Var.e(elapsedRealtime, z2, new mxg(h8aVar), grg.b);
                    return u;
                } catch (RuntimeException e) {
                    bc6Var.e(elapsedRealtime, z2, null, grg.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    public final void e(long j, boolean z, mxg mxgVar, grg grgVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        x7h x7hVar = this.a;
        org orgVar = org.b;
        x7hVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = x7hVar.i;
        if (hashMap.get(orgVar) == null || elapsedRealtime2 - ((Long) hashMap.get(orgVar)).longValue() > 30000) {
            hashMap.put(orgVar, Long.valueOf(elapsedRealtime2));
            ymf ymfVar = new ymf((byte) 13);
            ymfVar.c = f();
            ymf ymfVar2 = new ymf((byte) 12);
            ymfVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ymfVar2.d = Boolean.valueOf(z);
            ymfVar2.c = grgVar;
            ymfVar.b = new opg(ymfVar2);
            if (mxgVar != null) {
                ymfVar.d = mxgVar;
            }
            jqa jqaVar = new jqa((byte) 22, false);
            jqaVar.d = this.f;
            jqaVar.e = new myg(ymfVar);
            rz rzVar = new rz(jqaVar, 0);
            Task task = x7hVar.e;
            vsf.a(1, new bg1(x7hVar, rzVar, orgVar, task.isSuccessful() ? (String) task.getResult() : qf6.c.a(x7hVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        e8h e8hVar = this.b;
        int i = this.f == arg.b ? 24603 : 24602;
        short s = grgVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (e8hVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (e8hVar.b.get() == -1 || elapsedRealtime3 - e8hVar.b.get() > 1800000) {
                e8hVar.a.i(new mmd(0, Arrays.asList(new ft7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new fl2(e8hVar, elapsedRealtime3, (byte) 13));
            }
        }
    }
}
