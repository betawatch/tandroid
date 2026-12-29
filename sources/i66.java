// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i66 implements g66 {
    public final n3i a;
    public final u3i b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final qmh f;

    public i66(bch bchVar, n3i n3iVar, Executor executor) {
        this.a = n3iVar;
        this.c = executor;
        this.d = new AtomicReference(bchVar);
        bchVar.getClass();
        this.f = qmh.b;
        this.b = new u3i(do7.c().b(), (byte) 0);
    }

    public static final hmh i() {
        tjg tjgVar = new tjg();
        tjgVar.a = Float.valueOf(-1.0f);
        return new hmh(tjgVar);
    }

    @Override // k48
    public final tc4[] a() {
        return this.f == qmh.b ? l48.a : new tc4[]{l48.b};
    }

    @Override // g66, java.io.Closeable, java.lang.AutoCloseable
    @k28(x96.ON_DESTROY)
    public void close() {
        bch bchVar = (bch) this.d.getAndSet(null);
        if (bchVar == null) {
            return;
        }
        this.e.cancel();
        bchVar.t(this.c);
        zzf zzfVar = new zzf((byte) 23, false);
        zzfVar.d = this.f;
        zia ziaVar = new zia((byte) 24, false);
        ziaVar.c = i();
        zzfVar.e = new cuh(ziaVar);
        cz czVar = new cz(zzfVar, 1);
        n3i n3iVar = this.a;
        Task task = n3iVar.e;
        zkg.a(1, new ue1(n3iVar, czVar, enh.d, task.isSuccessful() ? (String) task.getResult() : u96.c.a(n3iVar.g), (byte) 3));
    }

    public final Task d(String str) {
        ryh.i(str, "Text can not be null");
        bch bchVar = (bch) this.d.get();
        ryh.j("LanguageIdentification has been closed", bchVar != null);
        return bchVar.a(this.c, new itg(this, bchVar, str, !((AtomicBoolean) bchVar.c).get(), (byte) 1), this.e.getToken());
    }

    public final Task e(String str) {
        ryh.i(str, "Text can not be null");
        bch bchVar = (bch) this.d.get();
        ryh.j("LanguageIdentification has been closed", bchVar != null);
        return bchVar.a(this.c, new itg(this, bchVar, str, !((AtomicBoolean) bchVar.c).get(), (byte) 0), this.e.getToken());
    }

    public final void f(long j, boolean z, sth sthVar, cth cthVar, wmh wmhVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        n3i n3iVar = this.a;
        enh enhVar = enh.b;
        n3iVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = n3iVar.i;
        if (hashMap.get(enhVar) == null || elapsedRealtime2 - ((Long) hashMap.get(enhVar)).longValue() > 30000) {
            hashMap.put(enhVar, Long.valueOf(elapsedRealtime2));
            zia ziaVar = new zia((byte) 24, false);
            ziaVar.c = i();
            sbg sbgVar = new sbg((byte) 17);
            sbgVar.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            sbgVar.d = Boolean.valueOf(z);
            sbgVar.c = wmhVar;
            ziaVar.b = new elh(sbgVar);
            if (sthVar != null) {
                ziaVar.e = sthVar;
            }
            if (cthVar != null) {
                ziaVar.d = cthVar;
            }
            zzf zzfVar = new zzf((byte) 23, false);
            zzfVar.d = this.f;
            zzfVar.e = new cuh(ziaVar);
            cz czVar = new cz(zzfVar, 0);
            Task task = n3iVar.e;
            zkg.a(1, new ue1(n3iVar, czVar, enhVar, task.isSuccessful() ? (String) task.getResult() : u96.c.a(n3iVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        u3i u3iVar = this.b;
        int i = this.f == qmh.b ? 24603 : 24602;
        short s = wmhVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (u3iVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (u3iVar.b.get() == -1 || elapsedRealtime3 - u3iVar.b.get() > 1800000) {
                u3iVar.a.i(new die(0, Arrays.asList(new vn7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ui2(u3iVar, elapsedRealtime3, (byte) 13));
            }
        }
    }
}
