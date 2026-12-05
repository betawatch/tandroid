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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p36 implements n36 {
    public final qaf a;
    public final waf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final ste f;

    public p36(bje bjeVar, qaf qafVar, Executor executor) {
        this.a = qafVar;
        this.c = executor;
        this.d = new AtomicReference(bjeVar);
        bjeVar.getClass();
        this.f = ste.b;
        this.b = new waf(al7.c().b(), (byte) 0);
    }

    public static final jte e() {
        egd egdVar = new egd();
        egdVar.b = Float.valueOf(-1.0f);
        return new jte(egdVar);
    }

    @Override // e08
    public final ab4[] a() {
        return this.f == ste.b ? f08.a : new ab4[]{f08.b};
    }

    public final Task c(final String str) {
        n4f.i(str, "Text can not be null");
        final bje bjeVar = (bje) this.d.get();
        n4f.j("LanguageIdentification has been closed", bjeVar != null);
        final boolean z = !((AtomicBoolean) bjeVar.c).get();
        return bjeVar.a(this.c, new Callable() { // from class: h6e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                p36 p36Var = p36.this;
                bje bjeVar2 = bjeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = bjeVar2.h(str2.substring(0, Math.min(str2.length(), rt7.d3)));
                    wyd wydVar = new wyd();
                    iv2 iv2Var = new iv2();
                    iv2Var.a = h;
                    wydVar.a = new cze(iv2Var);
                    p36Var.d(elapsedRealtime, z2, new f0f(wydVar), yte.b);
                    return h;
                } catch (RuntimeException e) {
                    p36Var.d(elapsedRealtime, z2, null, yte.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // n36, java.io.Closeable, java.lang.AutoCloseable
    @ly7(f76.ON_DESTROY)
    public void close() {
        bje bjeVar = (bje) this.d.getAndSet(null);
        if (bjeVar == null) {
            return;
        }
        this.e.cancel();
        bjeVar.g(this.c);
        ofa ofaVar = new ofa();
        ofaVar.c = this.f;
        c0e c0eVar = new c0e((byte) 7);
        c0eVar.c = e();
        ofaVar.d = new f1f(c0eVar);
        ey eyVar = new ey(ofaVar, 1);
        qaf qafVar = this.a;
        Task task = qafVar.e;
        wub.c(1, new ee1(qafVar, eyVar, gue.d, task.isSuccessful() ? (String) task.getResult() : c76.c.a(qafVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, f0f f0fVar, yte yteVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        qaf qafVar = this.a;
        gue gueVar = gue.b;
        qafVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = qafVar.i;
        if (hashMap.get(gueVar) == null || elapsedRealtime2 - ((Long) hashMap.get(gueVar)).longValue() > 30000) {
            hashMap.put(gueVar, Long.valueOf(elapsedRealtime2));
            c0e c0eVar = new c0e((byte) 7);
            c0eVar.c = e();
            c0e c0eVar2 = new c0e((byte) 6);
            c0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            c0eVar2.d = Boolean.valueOf(z);
            c0eVar2.c = yteVar;
            c0eVar.b = new gse(c0eVar2);
            if (f0fVar != null) {
                c0eVar.d = f0fVar;
            }
            ofa ofaVar = new ofa();
            ofaVar.c = this.f;
            ofaVar.d = new f1f(c0eVar);
            ey eyVar = new ey(ofaVar, 0);
            Task task = qafVar.e;
            wub.c(1, new ee1(qafVar, eyVar, gueVar, task.isSuccessful() ? (String) task.getResult() : c76.c.a(qafVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        waf wafVar = this.b;
        int i = this.f == ste.b ? 24603 : 24602;
        short s = yteVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (wafVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (wafVar.b.get() == -1 || elapsedRealtime3 - wafVar.b.get() > 1800000) {
                wafVar.a.i(new trb(0, Arrays.asList(new sk7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(wafVar, elapsedRealtime3, (byte) 10));
            }
        }
    }
}
