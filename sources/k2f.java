// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k2f extends tu6 {
    public boolean d;
    public final knf e;
    public final s1e f;
    public final auf h;
    public final aof n;

    public k2f(sx5 sx5Var, s1e s1eVar, auf aufVar) {
        super((byte) 1);
        this.d = true;
        mif.i(sx5Var, "ImageLabelerOptions can not be null");
        this.f = s1eVar;
        this.h = aufVar;
        l2f l2fVar = new l2f();
        l2fVar.a = Float.valueOf(sx5Var.a);
        this.e = new knf(l2fVar);
        this.n = new aof(ts7.c().b(), (byte) 1);
    }

    @Override // pu2
    public final synchronized void h() {
        this.f.zzb();
        auf aufVar = this.h;
        fq fqVar = new fq();
        fqVar.c = uif.b;
        iga igaVar = new iga((byte) 27, false);
        igaVar.b = this.e;
        h2e h2eVar = q2e.f;
        Object[] objArr = {zif.b};
        nrf.a(1, objArr);
        igaVar.c = new j5e(1, objArr);
        fqVar.d = new bnf(igaVar);
        mke.a(1, new if1(aufVar, new ty(fqVar, 0), fjf.e, aufVar.b(), (byte) 4));
    }

    @Override // pu2
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        auf aufVar = this.h;
        fq fqVar = new fq();
        fqVar.c = uif.b;
        mke.a(1, new if1(aufVar, new ty(fqVar, 0), fjf.d, aufVar.b(), (byte) 4));
    }

    @Override // tu6
    public final Object u(q16 q16Var) {
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(q16Var);
                w(zif.b, q16Var, elapsedRealtime);
                this.d = false;
            } catch (us7 e) {
                w(e.a == 14 ? zif.c : zif.d, q16Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void w(zif zifVar, q16 q16Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        auf aufVar = this.h;
        fjf fjfVar = fjf.b;
        aufVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (aufVar.c(fjfVar, elapsedRealtime2)) {
            aufVar.i.put(fjfVar, Long.valueOf(elapsedRealtime2));
            fq fqVar = new fq();
            fqVar.c = uif.b;
            r2e r2eVar = new r2e((byte) 15);
            pp2 pp2Var = new pp2((byte) 22, z);
            pp2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            pp2Var.c = zifVar;
            pp2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            pp2Var.e = bool;
            pp2Var.f = bool;
            r2eVar.b = new mhf(pp2Var);
            Bitmap bitmap = q16Var.a;
            mif.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            hsa hsaVar = new hsa((byte) 20, z);
            hsaVar.b = kgf.b;
            hsaVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            r2eVar.d = new ugf(hsaVar);
            r2eVar.c = this.e;
            fqVar.e = new qmf(r2eVar);
            mke.a(1, new if1(aufVar, new ty(fqVar, 0), fjfVar, aufVar.b(), (byte) 4));
        }
        r2e r2eVar2 = new r2e((byte) 8);
        r2eVar2.d = this.e;
        r2eVar2.b = zifVar;
        r2eVar2.c = Boolean.valueOf(this.d);
        mke.a(1, new utf(this.h, new cfe(r2eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        aof aofVar = this.n;
        short s = zifVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (aofVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (aofVar.b.get() == -1 || elapsedRealtime3 - aofVar.b.get() > 1800000) {
                aofVar.a.i(new p2c(0, Arrays.asList(new ls7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new mk2((Object) aofVar, elapsedRealtime3, (byte) 14));
            }
        }
    }
}
