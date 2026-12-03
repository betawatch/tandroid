// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rne extends qm6 {
    public boolean d;
    public final s8f e;
    public final ymd f;
    public final hff h;
    public final h9f n;

    public rne(eq5 eq5Var, ymd ymdVar, hff hffVar) {
        super((byte) 1);
        this.d = true;
        u2f.i(eq5Var, "ImageLabelerOptions can not be null");
        this.f = ymdVar;
        this.h = hffVar;
        l8f l8fVar = new l8f();
        l8fVar.a = Float.valueOf(eq5Var.a);
        this.e = new s8f(l8fVar);
        this.n = new h9f(ok7.c().b(), (byte) 1);
    }

    @Override // ps2
    public final synchronized void d() {
        this.f.zzb();
        hff hffVar = this.h;
        qp qpVar = new qp();
        qpVar.c = a4f.b;
        pib pibVar = new pib((byte) 21, false);
        pibVar.b = this.e;
        nnd nndVar = ynd.f;
        Object[] objArr = {f4f.b};
        ccf.a(1, objArr);
        pibVar.c = new rqd(1, objArr);
        qpVar.d = new i8f(pibVar);
        ttb.c(1, new de1(hffVar, new dy(qpVar, 0), l4f.e, hffVar.b(), (byte) 4));
    }

    @Override // ps2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        hff hffVar = this.h;
        qp qpVar = new qp();
        qpVar.c = a4f.b;
        ttb.c(1, new de1(hffVar, new dy(qpVar, 0), l4f.d, hffVar.b(), (byte) 4));
    }

    @Override // qm6
    public final Object h(cu5 cu5Var) {
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(cu5Var);
                i(f4f.b, cu5Var, elapsedRealtime);
                this.d = false;
            } catch (pk7 e) {
                i(e.a == 14 ? f4f.c : f4f.d, cu5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void i(f4f f4fVar, cu5 cu5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        hff hffVar = this.h;
        l4f l4fVar = l4f.b;
        hffVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (hffVar.c(l4fVar, elapsedRealtime2)) {
            hffVar.i.put(l4fVar, Long.valueOf(elapsedRealtime2));
            qp qpVar = new qp();
            qpVar.c = a4f.b;
            myd mydVar = new myd((byte) 9);
            rn2 rn2Var = new rn2((byte) 20, z);
            rn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            rn2Var.c = f4fVar;
            rn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            rn2Var.e = bool;
            rn2Var.f = bool;
            mydVar.b = new s2f(rn2Var);
            Bitmap bitmap = cu5Var.a;
            u2f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            ipb ipbVar = new ipb((byte) 15, z);
            ipbVar.b = q1f.b;
            ipbVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            mydVar.d = new a2f(ipbVar);
            mydVar.c = this.e;
            qpVar.e = new x7f(mydVar);
            ttb.c(1, new de1(hffVar, new dy(qpVar, 0), l4fVar, hffVar.b(), (byte) 4));
        }
        myd mydVar2 = new myd((byte) 2);
        mydVar2.d = this.e;
        mydVar2.b = f4fVar;
        mydVar2.c = Boolean.valueOf(this.d);
        ttb.c(1, new bff(this.h, new k0e(mydVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        h9f h9fVar = this.n;
        short s = f4fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (h9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (h9fVar.b.get() == -1 || elapsedRealtime3 - h9fVar.b.get() > 1800000) {
                h9fVar.a.i(new fqb(0, Arrays.asList(new gk7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(h9fVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
