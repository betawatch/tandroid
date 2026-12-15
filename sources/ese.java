// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ese extends np6 {
    public boolean d;
    public final edf e;
    public final lrd f;
    public final ujf h;
    public final udf n;

    public ese(xs5 xs5Var, lrd lrdVar, ujf ujfVar) {
        super((byte) 1);
        this.d = true;
        n7f.i(xs5Var, "ImageLabelerOptions can not be null");
        this.f = lrdVar;
        this.h = ujfVar;
        zid zidVar = new zid();
        zidVar.b = Float.valueOf(xs5Var.a);
        this.e = new edf(zidVar);
        this.n = new udf(cn7.c().b(), (byte) 1);
    }

    @Override // kt2
    public final synchronized void d() {
        this.f.zzb();
        ujf ujfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = n8f.b;
        ugc ugcVar = new ugc((byte) 19, false);
        ugcVar.b = this.e;
        asd asdVar = lsd.f;
        Object[] objArr = {s8f.b};
        ugf.a(1, objArr);
        ugcVar.c = new dvd(1, objArr);
        eqVar.d = new vcf(ugcVar);
        n4c.c(1, new re1(ujfVar, new oy(eqVar, 0), y8f.e, ujfVar.b(), (byte) 4));
    }

    @Override // kt2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        ujf ujfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = n8f.b;
        n4c.c(1, new re1(ujfVar, new oy(eqVar, 0), y8f.d, ujfVar.b(), (byte) 4));
    }

    @Override // np6
    public final Object h(vw5 vw5Var) {
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(vw5Var);
                i(s8f.b, vw5Var, elapsedRealtime);
                this.d = false;
            } catch (dn7 e) {
                i(e.a == 14 ? s8f.c : s8f.d, vw5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(s8f s8fVar, vw5 vw5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        ujf ujfVar = this.h;
        y8f y8fVar = y8f.b;
        ujfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (ujfVar.c(y8fVar, elapsedRealtime2)) {
            ujfVar.i.put(y8fVar, Long.valueOf(elapsedRealtime2));
            eq eqVar = new eq();
            eqVar.c = n8f.b;
            dyd dydVar = new dyd((byte) 11);
            mo2 mo2Var = new mo2((byte) 20, z);
            mo2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mo2Var.c = s8fVar;
            mo2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            mo2Var.e = bool;
            mo2Var.f = bool;
            dydVar.b = new f7f(mo2Var);
            Bitmap bitmap = vw5Var.a;
            n7f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            hza hzaVar = new hza((byte) 18, z);
            hzaVar.b = d6f.b;
            hzaVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            dydVar.d = new n6f(hzaVar);
            dydVar.c = this.e;
            eqVar.e = new kcf(dydVar);
            n4c.c(1, new re1(ujfVar, new oy(eqVar, 0), y8fVar, ujfVar.b(), (byte) 4));
        }
        dyd dydVar2 = new dyd((byte) 4);
        dydVar2.d = this.e;
        dydVar2.b = s8fVar;
        dydVar2.c = Boolean.valueOf(this.d);
        n4c.c(1, new ojf(this.h, new x4e(dydVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        udf udfVar = this.n;
        short s = s8fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (udfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (udfVar.b.get() == -1 || elapsedRealtime3 - udfVar.b.get() > 1800000) {
                udfVar.a.i(new qub(0, Arrays.asList(new um7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(udfVar, elapsedRealtime3, (byte) 12));
            }
        }
    }
}
