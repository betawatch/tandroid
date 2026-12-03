// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rne extends sm6 {
    public boolean d;
    public final s8f e;
    public final ymd f;
    public final hff h;
    public final h9f n;

    public rne(gq5 gq5Var, ymd ymdVar, hff hffVar) {
        super((byte) 1);
        this.d = true;
        u2f.i(gq5Var, "ImageLabelerOptions can not be null");
        this.f = ymdVar;
        this.h = hffVar;
        l8f l8fVar = new l8f();
        l8fVar.a = Float.valueOf(gq5Var.a);
        this.e = new s8f(l8fVar);
        this.n = new h9f(pk7.c().b(), (byte) 1);
    }

    @Override // qs2
    public final synchronized void d() {
        this.f.zzb();
        hff hffVar = this.h;
        rp rpVar = new rp();
        rpVar.c = a4f.b;
        qib qibVar = new qib((byte) 21, false);
        qibVar.b = this.e;
        nnd nndVar = ynd.f;
        Object[] objArr = {f4f.b};
        ccf.a(1, objArr);
        qibVar.c = new rqd(1, objArr);
        rpVar.d = new i8f(qibVar);
        zzb.c(1, new ee1(hffVar, new ey(rpVar, 0), l4f.e, hffVar.b(), (byte) 4));
    }

    @Override // qs2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        hff hffVar = this.h;
        rp rpVar = new rp();
        rpVar.c = a4f.b;
        zzb.c(1, new ee1(hffVar, new ey(rpVar, 0), l4f.d, hffVar.b(), (byte) 4));
    }

    @Override // sm6
    public final Object h(eu5 eu5Var) {
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(eu5Var);
                i(f4f.b, eu5Var, elapsedRealtime);
                this.d = false;
            } catch (qk7 e) {
                i(e.a == 14 ? f4f.c : f4f.d, eu5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void i(f4f f4fVar, eu5 eu5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        hff hffVar = this.h;
        l4f l4fVar = l4f.b;
        hffVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (hffVar.c(l4fVar, elapsedRealtime2)) {
            hffVar.i.put(l4fVar, Long.valueOf(elapsedRealtime2));
            rp rpVar = new rp();
            rpVar.c = a4f.b;
            myd mydVar = new myd((byte) 9);
            sn2 sn2Var = new sn2((byte) 20, z);
            sn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            sn2Var.c = f4fVar;
            sn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            sn2Var.e = bool;
            sn2Var.f = bool;
            mydVar.b = new s2f(sn2Var);
            Bitmap bitmap = eu5Var.a;
            u2f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            jpb jpbVar = new jpb((byte) 15, z);
            jpbVar.b = q1f.b;
            jpbVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            mydVar.d = new a2f(jpbVar);
            mydVar.c = this.e;
            rpVar.e = new x7f(mydVar);
            zzb.c(1, new ee1(hffVar, new ey(rpVar, 0), l4fVar, hffVar.b(), (byte) 4));
        }
        myd mydVar2 = new myd((byte) 2);
        mydVar2.d = this.e;
        mydVar2.b = f4fVar;
        mydVar2.c = Boolean.valueOf(this.d);
        zzb.c(1, new bff(this.h, new k0e(mydVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        h9f h9fVar = this.n;
        short s = f4fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (h9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (h9fVar.b.get() == -1 || elapsedRealtime3 - h9fVar.b.get() > 1800000) {
                h9fVar.a.i(new gqb(0, Arrays.asList(new hk7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new pi2(h9fVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
