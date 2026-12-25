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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ic6 implements gc6 {
    public final xof a;
    public final epf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final a8f f;

    public ic6(kxe kxeVar, xof xofVar, Executor executor) {
        this.a = xofVar;
        this.c = executor;
        this.d = new AtomicReference(kxeVar);
        kxeVar.getClass();
        this.f = a8f.b;
        this.b = new epf(rt7.c().b(), (byte) 0);
    }

    public static final r7f f() {
        kkd kkdVar = new kkd();
        kkdVar.b = Float.valueOf(-1.0f);
        return new r7f(kkdVar);
    }

    @Override // r98
    public final ng4[] a() {
        return this.f == a8f.b ? s98.a : new ng4[]{s98.b};
    }

    @Override // gc6, java.io.Closeable, java.lang.AutoCloseable
    @r78(ag6.ON_DESTROY)
    public void close() {
        kxe kxeVar = (kxe) this.d.getAndSet(null);
        if (kxeVar == null) {
            return;
        }
        this.e.cancel();
        kxeVar.t(this.c);
        fld fldVar = new fld((byte) 21, false);
        fldVar.d = this.f;
        x3e x3eVar = new x3e((byte) 13);
        x3eVar.c = f();
        fldVar.e = new mff(x3eVar);
        tz tzVar = new tz(fldVar, 1);
        xof xofVar = this.a;
        Task task = xofVar.e;
        u9e.a(1, new gg1(xofVar, tzVar, o8f.d, task.isSuccessful() ? (String) task.getResult() : xf6.c.a(xofVar.g), (byte) 3));
    }

    public final Task d(final String str) {
        rjf.i(str, "Text can not be null");
        final kxe kxeVar = (kxe) this.d.get();
        rjf.j("LanguageIdentification has been closed", kxeVar != null);
        final boolean z = !((AtomicBoolean) kxeVar.c).get();
        return kxeVar.a(this.c, new Callable() { // from class: rke
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ic6 ic6Var = ic6.this;
                kxe kxeVar2 = kxeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String u = kxeVar2.u(str2.substring(0, Math.min(str2.length(), v28.d3)));
                    mkd mkdVar = new mkd((byte) 12);
                    a36 a36Var = new a36((byte) 3);
                    a36Var.b = u;
                    mkdVar.b = new jdf(a36Var);
                    ic6Var.e(elapsedRealtime, z2, new mef(mkdVar), g8f.b);
                    return u;
                } catch (RuntimeException e) {
                    ic6Var.e(elapsedRealtime, z2, null, g8f.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    public final void e(long j, boolean z, mef mefVar, g8f g8fVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        xof xofVar = this.a;
        o8f o8fVar = o8f.b;
        xofVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = xofVar.i;
        if (hashMap.get(o8fVar) == null || elapsedRealtime2 - ((Long) hashMap.get(o8fVar)).longValue() > 30000) {
            hashMap.put(o8fVar, Long.valueOf(elapsedRealtime2));
            x3e x3eVar = new x3e((byte) 13);
            x3eVar.c = f();
            x3e x3eVar2 = new x3e((byte) 12);
            x3eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            x3eVar2.d = Boolean.valueOf(z);
            x3eVar2.c = g8fVar;
            x3eVar.b = new o6f(x3eVar2);
            if (mefVar != null) {
                x3eVar.d = mefVar;
            }
            fld fldVar = new fld((byte) 21, false);
            fldVar.d = this.f;
            fldVar.e = new mff(x3eVar);
            tz tzVar = new tz(fldVar, 0);
            Task task = xofVar.e;
            u9e.a(1, new gg1(xofVar, tzVar, o8fVar, task.isSuccessful() ? (String) task.getResult() : xf6.c.a(xofVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        epf epfVar = this.b;
        int i = this.f == a8f.b ? 24603 : 24602;
        short s = g8fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (epfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (epfVar.b.get() == -1 || elapsedRealtime3 - epfVar.b.get() > 1800000) {
                epfVar.a.i(new k3c(0, Arrays.asList(new jt7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new nl2(epfVar, elapsedRealtime3, (byte) 13));
            }
        }
    }
}
