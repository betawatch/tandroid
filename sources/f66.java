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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f66 implements d66 {
    public final uzh a;
    public final b0i b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final wih f;

    public f66(h8h h8hVar, uzh uzhVar, Executor executor) {
        this.a = uzhVar;
        this.c = executor;
        this.d = new AtomicReference(h8hVar);
        h8hVar.getClass();
        this.f = wih.b;
        this.b = new b0i(ym7.c().b(), (byte) 0);
    }

    public static final nih f() {
        zfg zfgVar = new zfg();
        zfgVar.a = Float.valueOf(-1.0f);
        return new nih(zfgVar);
    }

    @Override // t28
    public final sc4[] a() {
        return this.f == wih.b ? u28.a : new sc4[]{u28.b};
    }

    @Override // d66, java.io.Closeable, java.lang.AutoCloseable
    @t08(t96.ON_DESTROY)
    public void close() {
        h8h h8hVar = (h8h) this.d.getAndSet(null);
        if (h8hVar == null) {
            return;
        }
        this.e.cancel();
        h8hVar.t(this.c);
        ewf ewfVar = new ewf((byte) 23, false);
        ewfVar.d = this.f;
        y7g y7gVar = new y7g((byte) 18);
        y7gVar.c = f();
        ewfVar.e = new iqh(y7gVar);
        cz czVar = new cz(ewfVar, 1);
        uzh uzhVar = this.a;
        Task task = uzhVar.e;
        fhg.a(1, new te1(uzhVar, czVar, kjh.d, task.isSuccessful() ? (String) task.getResult() : q96.c.a(uzhVar.g), (byte) 3));
    }

    public final Task d(final String str) {
        dvh.i(str, "Text can not be null");
        final h8h h8hVar = (h8h) this.d.get();
        dvh.j("LanguageIdentification has been closed", h8hVar != null);
        final boolean z = !((AtomicBoolean) h8hVar.c).get();
        return h8hVar.a(this.c, new Callable() { // from class: nvg
            @Override // java.util.concurrent.Callable
            public final Object call() {
                f66 f66Var = f66.this;
                h8h h8hVar2 = h8hVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String u = h8hVar2.u(str2.substring(0, Math.min(str2.length(), yv7.d3)));
                    vrf vrfVar = new vrf((byte) 13);
                    lv2 lv2Var = new lv2((byte) 4);
                    lv2Var.b = u;
                    vrfVar.b = new foh(lv2Var);
                    f66Var.e(elapsedRealtime, z2, new iph(vrfVar), cjh.b);
                    return u;
                } catch (RuntimeException e) {
                    f66Var.e(elapsedRealtime, z2, null, cjh.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    public final void e(long j, boolean z, iph iphVar, cjh cjhVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        uzh uzhVar = this.a;
        kjh kjhVar = kjh.b;
        uzhVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = uzhVar.i;
        if (hashMap.get(kjhVar) == null || elapsedRealtime2 - ((Long) hashMap.get(kjhVar)).longValue() > 30000) {
            hashMap.put(kjhVar, Long.valueOf(elapsedRealtime2));
            y7g y7gVar = new y7g((byte) 18);
            y7gVar.c = f();
            y7g y7gVar2 = new y7g((byte) 17);
            y7gVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            y7gVar2.d = Boolean.valueOf(z);
            y7gVar2.c = cjhVar;
            y7gVar.b = new khh(y7gVar2);
            if (iphVar != null) {
                y7gVar.d = iphVar;
            }
            ewf ewfVar = new ewf((byte) 23, false);
            ewfVar.d = this.f;
            ewfVar.e = new iqh(y7gVar);
            cz czVar = new cz(ewfVar, 0);
            Task task = uzhVar.e;
            fhg.a(1, new te1(uzhVar, czVar, kjhVar, task.isSuccessful() ? (String) task.getResult() : q96.c.a(uzhVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        b0i b0iVar = this.b;
        int i = this.f == wih.b ? 24603 : 24602;
        short s = cjhVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (b0iVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (b0iVar.b.get() == -1 || elapsedRealtime3 - b0iVar.b.get() > 1800000) {
                b0iVar.a.i(new hfe(0, Arrays.asList(new qm7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ti2(b0iVar, elapsedRealtime3, (byte) 13));
            }
        }
    }
}
