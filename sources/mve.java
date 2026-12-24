// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mve extends bq6 {
    public boolean d;
    public final mgf e;
    public final tud f;
    public final cnf h;
    public final bhf n;

    public mve(it5 it5Var, tud tudVar, cnf cnfVar) {
        super((byte) 1);
        this.d = true;
        raf.i(it5Var, "ImageLabelerOptions can not be null");
        this.f = tudVar;
        this.h = cnfVar;
        dgd dgdVar = new dgd((byte) 12);
        dgdVar.b = Float.valueOf(it5Var.a);
        this.e = new mgf(dgdVar);
        this.n = new bhf(eo7.c().b(), (byte) 1);
    }

    @Override // it2
    public final synchronized void d() {
        this.f.zzb();
        cnf cnfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = vbf.b;
        zob zobVar = new zob((byte) 21, false);
        zobVar.b = this.e;
        ivd ivdVar = tvd.f;
        Object[] objArr = {acf.b};
        zjf.a(1, objArr);
        zobVar.c = new myd(1, objArr);
        eqVar.d = new dgf(zobVar);
        m0c.c(1, new ne1(cnfVar, new oy(eqVar, 0), gcf.e, cnfVar.b(), (byte) 4));
    }

    @Override // it2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        cnf cnfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = vbf.b;
        m0c.c(1, new ne1(cnfVar, new oy(eqVar, 0), gcf.d, cnfVar.b(), (byte) 4));
    }

    @Override // bq6
    public final Object h(fx5 fx5Var) {
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(fx5Var);
                i(acf.b, fx5Var, elapsedRealtime);
                this.d = false;
            } catch (fo7 e) {
                i(e.a == 14 ? acf.c : acf.d, fx5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(acf acfVar, fx5 fx5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        cnf cnfVar = this.h;
        gcf gcfVar = gcf.b;
        cnfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (cnfVar.c(gcfVar, elapsedRealtime2)) {
            cnfVar.i.put(gcfVar, Long.valueOf(elapsedRealtime2));
            eq eqVar = new eq();
            eqVar.c = vbf.b;
            b0e b0eVar = new b0e((byte) 12);
            ko2 ko2Var = new ko2((byte) 19, z);
            ko2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ko2Var.c = acfVar;
            ko2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            ko2Var.e = bool;
            ko2Var.f = bool;
            b0eVar.b = new naf(ko2Var);
            Bitmap bitmap = fx5Var.a;
            raf.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            awb awbVar = new awb((byte) 15, z);
            awbVar.b = l9f.b;
            awbVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            b0eVar.d = new v9f(awbVar);
            b0eVar.c = this.e;
            eqVar.e = new sff(b0eVar);
            m0c.c(1, new ne1(cnfVar, new oy(eqVar, 0), gcfVar, cnfVar.b(), (byte) 4));
        }
        b0e b0eVar2 = new b0e((byte) 5);
        b0eVar2.d = this.e;
        b0eVar2.b = acfVar;
        b0eVar2.c = Boolean.valueOf(this.d);
        m0c.c(1, new wmf(this.h, new f8e(b0eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        bhf bhfVar = this.n;
        short s = acfVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (bhfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (bhfVar.b.get() == -1 || elapsedRealtime3 - bhfVar.b.get() > 1800000) {
                bhfVar.a.i(new wwb(0, Arrays.asList(new wn7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(bhfVar, elapsedRealtime3, (byte) 12));
            }
        }
    }
}
