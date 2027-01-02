// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u06 implements s06 {
    public final vai a;
    public final cbi b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final xth f;

    public u06(ijh ijhVar, vai vaiVar, Executor executor) {
        this.a = vaiVar;
        this.c = executor;
        this.d = new AtomicReference(ijhVar);
        ijhVar.getClass();
        this.f = xth.b;
        this.b = new cbi(ih7.c().b(), (byte) 0);
    }

    public static final oth i() {
        pcb pcbVar = new pcb((byte) 16);
        pcbVar.b = Float.valueOf(-1.0f);
        return new oth(pcbVar);
    }

    @Override // kx7
    public final a94[] a() {
        return this.f == xth.b ? lx7.a : new a94[]{lx7.b};
    }

    @Override // s06, java.io.Closeable, java.lang.AutoCloseable
    @mv7(h46.ON_DESTROY)
    public void close() {
        ijh ijhVar = (ijh) this.d.getAndSet(null);
        if (ijhVar == null) {
            return;
        }
        this.e.cancel();
        ijhVar.u(this.c);
        m7g m7gVar = new m7g((byte) 25, false);
        m7gVar.d = this.f;
        f8a f8aVar = new f8a();
        f8aVar.b = i();
        m7gVar.e = new j1i(f8aVar);
        xy xyVar = new xy(m7gVar, 1);
        vai vaiVar = this.a;
        Task task = vaiVar.e;
        zlg.a(1, new zd1(vaiVar, xyVar, luh.d, task.isSuccessful() ? (String) task.getResult() : e46.c.a(vaiVar.g), (byte) 3));
    }

    public final Task d(String str) {
        c7i.i(str, "Text can not be null");
        ijh ijhVar = (ijh) this.d.get();
        c7i.j("LanguageIdentification has been closed", ijhVar != null);
        return ijhVar.a(this.c, new p0h(this, ijhVar, str, !((AtomicBoolean) ijhVar.c).get(), (byte) 1), this.e.getToken());
    }

    public final Task e(String str) {
        c7i.i(str, "Text can not be null");
        ijh ijhVar = (ijh) this.d.get();
        c7i.j("LanguageIdentification has been closed", ijhVar != null);
        return ijhVar.a(this.c, new p0h(this, ijhVar, str, !((AtomicBoolean) ijhVar.c).get(), (byte) 0), this.e.getToken());
    }

    public final void f(long j, boolean z, z0i z0iVar, j0i j0iVar, duh duhVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        vai vaiVar = this.a;
        luh luhVar = luh.b;
        vaiVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = vaiVar.i;
        if (hashMap.get(luhVar) == null || elapsedRealtime2 - ((Long) hashMap.get(luhVar)).longValue() > 30000) {
            hashMap.put(luhVar, Long.valueOf(elapsedRealtime2));
            f8a f8aVar = new f8a();
            f8aVar.b = i();
            mlf mlfVar = new mlf((byte) 24);
            mlfVar.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mlfVar.d = Boolean.valueOf(z);
            mlfVar.c = duhVar;
            f8aVar.a = new lsh(mlfVar);
            if (z0iVar != null) {
                f8aVar.d = z0iVar;
            }
            if (j0iVar != null) {
                f8aVar.c = j0iVar;
            }
            m7g m7gVar = new m7g((byte) 25, false);
            m7gVar.d = this.f;
            m7gVar.e = new j1i(f8aVar);
            xy xyVar = new xy(m7gVar, 0);
            Task task = vaiVar.e;
            zlg.a(1, new zd1(vaiVar, xyVar, luhVar, task.isSuccessful() ? (String) task.getResult() : e46.c.a(vaiVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        cbi cbiVar = this.b;
        int i = this.f == xth.b ? 24603 : 24602;
        short s = duhVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (cbiVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (cbiVar.b.get() == -1 || elapsedRealtime3 - cbiVar.b.get() > 1800000) {
                cbiVar.a.i(new kre(0, Arrays.asList(new ah7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new mg2(cbiVar, elapsedRealtime3, (byte) 13));
            }
        }
    }
}
