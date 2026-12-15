// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ase extends kp6 {
    public boolean d;
    public final adf e;
    public final hrd f;
    public final qjf h;
    public final qdf n;

    public ase(us5 us5Var, hrd hrdVar, qjf qjfVar) {
        super((byte) 1);
        this.d = true;
        j7f.i(us5Var, "ImageLabelerOptions can not be null");
        this.f = hrdVar;
        this.h = qjfVar;
        vid vidVar = new vid();
        vidVar.b = Float.valueOf(us5Var.a);
        this.e = new adf(vidVar);
        this.n = new qdf(zm7.c().b(), (byte) 1);
    }

    @Override // kt2
    public final synchronized void d() {
        this.f.zzb();
        qjf qjfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = j8f.b;
        qgc qgcVar = new qgc((byte) 19, false);
        qgcVar.b = this.e;
        wrd wrdVar = hsd.f;
        Object[] objArr = {o8f.b};
        qgf.a(1, objArr);
        qgcVar.c = new zud(1, objArr);
        eqVar.d = new rcf(qgcVar);
        j4c.c(1, new re1(qjfVar, new oy(eqVar, 0), u8f.e, qjfVar.b(), (byte) 4));
    }

    @Override // kt2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        qjf qjfVar = this.h;
        eq eqVar = new eq();
        eqVar.c = j8f.b;
        j4c.c(1, new re1(qjfVar, new oy(eqVar, 0), u8f.d, qjfVar.b(), (byte) 4));
    }

    @Override // kp6
    public final Object h(sw5 sw5Var) {
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(sw5Var);
                i(o8f.b, sw5Var, elapsedRealtime);
                this.d = false;
            } catch (an7 e) {
                i(e.a == 14 ? o8f.c : o8f.d, sw5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(o8f o8fVar, sw5 sw5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        qjf qjfVar = this.h;
        u8f u8fVar = u8f.b;
        qjfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (qjfVar.c(u8fVar, elapsedRealtime2)) {
            qjfVar.i.put(u8fVar, Long.valueOf(elapsedRealtime2));
            eq eqVar = new eq();
            eqVar.c = j8f.b;
            zxd zxdVar = new zxd((byte) 11);
            mo2 mo2Var = new mo2((byte) 20, z);
            mo2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mo2Var.c = o8fVar;
            mo2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            mo2Var.e = bool;
            mo2Var.f = bool;
            zxdVar.b = new b7f(mo2Var);
            Bitmap bitmap = sw5Var.a;
            j7f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            eza ezaVar = new eza((byte) 18, z);
            ezaVar.b = z5f.b;
            ezaVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            zxdVar.d = new j6f(ezaVar);
            zxdVar.c = this.e;
            eqVar.e = new gcf(zxdVar);
            j4c.c(1, new re1(qjfVar, new oy(eqVar, 0), u8fVar, qjfVar.b(), (byte) 4));
        }
        zxd zxdVar2 = new zxd((byte) 4);
        zxdVar2.d = this.e;
        zxdVar2.b = o8fVar;
        zxdVar2.c = Boolean.valueOf(this.d);
        j4c.c(1, new kjf(this.h, new t4e(zxdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        qdf qdfVar = this.n;
        short s = o8fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (qdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (qdfVar.b.get() == -1 || elapsedRealtime3 - qdfVar.b.get() > 1800000) {
                qdfVar.a.i(new mub(0, Arrays.asList(new rm7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(qdfVar, elapsedRealtime3, (byte) 12));
            }
        }
    }
}
