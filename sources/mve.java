// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mve extends bq6 {
    public boolean d;
    public final ngf e;
    public final tud f;
    public final dnf h;
    public final chf n;

    public mve(it5 it5Var, tud tudVar, dnf dnfVar) {
        super((byte) 1);
        this.d = true;
        saf.i(it5Var, "ImageLabelerOptions can not be null");
        this.f = tudVar;
        this.h = dnfVar;
        dgd dgdVar = new dgd((byte) 12);
        dgdVar.b = Float.valueOf(it5Var.a);
        this.e = new ngf(dgdVar);
        this.n = new chf(eo7.c().b(), (byte) 1);
    }

    @Override // it2
    public final synchronized void d() {
        this.f.zzb();
        dnf dnfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = wbf.b;
        zob zobVar = new zob((byte) 21, false);
        zobVar.b = this.e;
        ivd ivdVar = tvd.f;
        Object[] objArr = {bcf.b};
        akf.a(1, objArr);
        zobVar.c = new myd(1, objArr);
        eqVar.d = new egf(zobVar);
        m0c.c(1, new ne1(dnfVar, new oy(eqVar, 0), hcf.e, dnfVar.b(), (byte) 4));
    }

    @Override // it2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        dnf dnfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = wbf.b;
        m0c.c(1, new ne1(dnfVar, new oy(eqVar, 0), hcf.d, dnfVar.b(), (byte) 4));
    }

    @Override // bq6
    public final Object h(fx5 fx5Var) {
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(fx5Var);
                i(bcf.b, fx5Var, elapsedRealtime);
                this.d = false;
            } catch (fo7 e) {
                i(e.a == 14 ? bcf.c : bcf.d, fx5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(bcf bcfVar, fx5 fx5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        dnf dnfVar = this.h;
        hcf hcfVar = hcf.b;
        dnfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (dnfVar.c(hcfVar, elapsedRealtime2)) {
            dnfVar.i.put(hcfVar, Long.valueOf(elapsedRealtime2));
            eq eqVar = new eq();
            eqVar.c = wbf.b;
            b0e b0eVar = new b0e((byte) 12);
            ko2 ko2Var = new ko2((byte) 19, z);
            ko2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ko2Var.c = bcfVar;
            ko2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            ko2Var.e = bool;
            ko2Var.f = bool;
            b0eVar.b = new oaf(ko2Var);
            Bitmap bitmap = fx5Var.a;
            saf.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            awb awbVar = new awb((byte) 15, z);
            awbVar.b = m9f.b;
            awbVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            b0eVar.d = new w9f(awbVar);
            b0eVar.c = this.e;
            eqVar.e = new tff(b0eVar);
            m0c.c(1, new ne1(dnfVar, new oy(eqVar, 0), hcfVar, dnfVar.b(), (byte) 4));
        }
        b0e b0eVar2 = new b0e((byte) 5);
        b0eVar2.d = this.e;
        b0eVar2.b = bcfVar;
        b0eVar2.c = Boolean.valueOf(this.d);
        m0c.c(1, new xmf(this.h, new f8e(b0eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        chf chfVar = this.n;
        short s = bcfVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (chfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (chfVar.b.get() == -1 || elapsedRealtime3 - chfVar.b.get() > 1800000) {
                chfVar.a.i(new wwb(0, Arrays.asList(new wn7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(chfVar, elapsedRealtime3, (byte) 12));
            }
        }
    }
}
