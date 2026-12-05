// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gpe extends cn6 {
    public boolean d;
    public final haf e;
    public final ood f;
    public final xgf h;
    public final waf n;

    public gpe(nq5 nq5Var, ood oodVar, xgf xgfVar) {
        super((byte) 1);
        this.d = true;
        n4f.i(nq5Var, "ImageLabelerOptions can not be null");
        this.f = oodVar;
        this.h = xgfVar;
        hpe hpeVar = new hpe();
        hpeVar.a = Float.valueOf(nq5Var.a);
        this.e = new haf(hpeVar);
        this.n = new waf(al7.c().b(), (byte) 1);
    }

    @Override // qs2
    public final synchronized void d() {
        this.f.zzb();
        xgf xgfVar = this.h;
        rp rpVar = new rp();
        rpVar.c = r5f.b;
        dkb dkbVar = new dkb((byte) 21, false);
        dkbVar.b = this.e;
        dpd dpdVar = opd.f;
        Object[] objArr = {w5f.b};
        udf.a(1, objArr);
        dkbVar.c = new hsd(1, objArr);
        rpVar.d = new y9f(dkbVar);
        wub.c(1, new ee1(xgfVar, new ey(rpVar, 0), c6f.e, xgfVar.b(), (byte) 4));
    }

    @Override // qs2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        xgf xgfVar = this.h;
        rp rpVar = new rp();
        rpVar.c = r5f.b;
        wub.c(1, new ee1(xgfVar, new ey(rpVar, 0), c6f.d, xgfVar.b(), (byte) 4));
    }

    @Override // cn6
    public final Object h(lu5 lu5Var) {
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(lu5Var);
                i(w5f.b, lu5Var, elapsedRealtime);
                this.d = false;
            } catch (bl7 e) {
                i(e.a == 14 ? w5f.c : w5f.d, lu5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void i(w5f w5fVar, lu5 lu5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        xgf xgfVar = this.h;
        c6f c6fVar = c6f.b;
        xgfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (xgfVar.c(c6fVar, elapsedRealtime2)) {
            xgfVar.i.put(c6fVar, Long.valueOf(elapsedRealtime2));
            rp rpVar = new rp();
            rpVar.c = r5f.b;
            c0e c0eVar = new c0e((byte) 9);
            rn2 rn2Var = new rn2((byte) 20, z);
            rn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            rn2Var.c = w5fVar;
            rn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            rn2Var.e = bool;
            rn2Var.f = bool;
            c0eVar.b = new j4f(rn2Var);
            Bitmap bitmap = lu5Var.a;
            n4f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            wqb wqbVar = new wqb((byte) 15, z);
            wqbVar.b = h3f.b;
            wqbVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            c0eVar.d = new r3f(wqbVar);
            c0eVar.c = this.e;
            rpVar.e = new n9f(c0eVar);
            wub.c(1, new ee1(xgfVar, new ey(rpVar, 0), c6fVar, xgfVar.b(), (byte) 4));
        }
        c0e c0eVar2 = new c0e((byte) 2);
        c0eVar2.d = this.e;
        c0eVar2.b = w5fVar;
        c0eVar2.c = Boolean.valueOf(this.d);
        wub.c(1, new rgf(this.h, new a2e(c0eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        waf wafVar = this.n;
        short s = w5fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (wafVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (wafVar.b.get() == -1 || elapsedRealtime3 - wafVar.b.get() > 1800000) {
                wafVar.a.i(new trb(0, Arrays.asList(new sk7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(wafVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
