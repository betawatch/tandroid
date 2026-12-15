// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qre extends ip6 {
    public boolean d;
    public final qcf e;
    public final xqd f;
    public final gjf h;
    public final gdf n;

    public qre(ss5 ss5Var, xqd xqdVar, gjf gjfVar) {
        super((byte) 1);
        this.d = true;
        z6f.i(ss5Var, "ImageLabelerOptions can not be null");
        this.f = xqdVar;
        this.h = gjfVar;
        mid midVar = new mid();
        midVar.b = Float.valueOf(ss5Var.a);
        this.e = new qcf(midVar);
        this.n = new gdf(wm7.c().b(), (byte) 1);
    }

    @Override // kt2
    public final synchronized void d() {
        this.f.zzb();
        gjf gjfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = z7f.b;
        bza bzaVar = new bza((byte) 23, false);
        bzaVar.b = this.e;
        mrd mrdVar = xrd.f;
        Object[] objArr = {e8f.b};
        ggf.a(1, objArr);
        bzaVar.c = new pud(1, objArr);
        eqVar.d = new hcf(bzaVar);
        c4c.c(1, new re1(gjfVar, new oy(eqVar, 0), k8f.e, gjfVar.b(), (byte) 4));
    }

    @Override // kt2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        gjf gjfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = z7f.b;
        c4c.c(1, new re1(gjfVar, new oy(eqVar, 0), k8f.d, gjfVar.b(), (byte) 4));
    }

    @Override // ip6
    public final Object h(qw5 qw5Var) {
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(qw5Var);
                i(e8f.b, qw5Var, elapsedRealtime);
                this.d = false;
            } catch (xm7 e) {
                i(e.a == 14 ? e8f.c : e8f.d, qw5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(e8f e8fVar, qw5 qw5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        gjf gjfVar = this.h;
        k8f k8fVar = k8f.b;
        gjfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (gjfVar.c(k8fVar, elapsedRealtime2)) {
            gjfVar.i.put(k8fVar, Long.valueOf(elapsedRealtime2));
            eq eqVar = new eq();
            eqVar.c = z7f.b;
            pxd pxdVar = new pxd((byte) 11);
            mo2 mo2Var = new mo2((byte) 20, z);
            mo2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mo2Var.c = e8fVar;
            mo2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            mo2Var.e = bool;
            mo2Var.f = bool;
            pxdVar.b = new r6f(mo2Var);
            Bitmap bitmap = qw5Var.a;
            z6f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            jgc jgcVar = new jgc((byte) 16, z);
            jgcVar.b = p5f.b;
            jgcVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            pxdVar.d = new z5f(jgcVar);
            pxdVar.c = this.e;
            eqVar.e = new wbf(pxdVar);
            c4c.c(1, new re1(gjfVar, new oy(eqVar, 0), k8fVar, gjfVar.b(), (byte) 4));
        }
        pxd pxdVar2 = new pxd((byte) 4);
        pxdVar2.d = this.e;
        pxdVar2.b = e8fVar;
        pxdVar2.c = Boolean.valueOf(this.d);
        c4c.c(1, new ajf(this.h, new j4e(pxdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        gdf gdfVar = this.n;
        short s = e8fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (gdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (gdfVar.b.get() == -1 || elapsedRealtime3 - gdfVar.b.get() > 1800000) {
                gdfVar.a.i(new fub(0, Arrays.asList(new om7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(gdfVar, elapsedRealtime3, (byte) 12));
            }
        }
    }
}
