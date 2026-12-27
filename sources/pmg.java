// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pmg extends uv6 {
    public boolean d;
    public final o7h e;
    public final ylf f;
    public final eeh h;
    public final e8h n;

    public pmg(oy5 oy5Var, ylf ylfVar, eeh eehVar) {
        super((byte) 1);
        this.d = true;
        t2h.i(oy5Var, "ImageLabelerOptions can not be null");
        this.f = ylfVar;
        this.h = eehVar;
        eff effVar = new eff();
        effVar.b = Float.valueOf(oy5Var.a);
        this.e = new o7h(effVar);
        this.n = new e8h(nt7.c().b(), (byte) 1);
    }

    @Override // jv2
    public final synchronized void h() {
        this.f.zzb();
        eeh eehVar = this.h;
        dr drVar = new dr();
        drVar.c = y2h.b;
        m7b m7bVar = new m7b((byte) 24, false);
        m7bVar.b = this.e;
        nmf nmfVar = wmf.f;
        Object[] objArr = {d3h.b};
        wbh.a(1, objArr);
        m7bVar.c = new qpf(1, objArr);
        drVar.d = new f7h(m7bVar);
        vsf.a(1, new bg1(eehVar, new rz(drVar, 0), j3h.e, eehVar.b(), (byte) 4));
    }

    @Override // jv2
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        eeh eehVar = this.h;
        dr drVar = new dr();
        drVar.c = y2h.b;
        vsf.a(1, new bg1(eehVar, new rz(drVar, 0), j3h.d, eehVar.b(), (byte) 4));
    }

    @Override // uv6
    public final Object u(n26 n26Var) {
        ArrayList e;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                e = this.f.e(n26Var);
                v(d3h.b, n26Var, elapsedRealtime);
                this.d = false;
            } catch (ot7 e2) {
                v(e2.a == 14 ? d3h.c : d3h.d, n26Var, elapsedRealtime);
                throw e2;
            }
        }
        return e;
    }

    public final void v(d3h d3hVar, n26 n26Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        eeh eehVar = this.h;
        j3h j3hVar = j3h.b;
        eehVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (eehVar.c(j3hVar, elapsedRealtime2)) {
            eehVar.i.put(j3hVar, Long.valueOf(elapsedRealtime2));
            dr drVar = new dr();
            drVar.c = y2h.b;
            ymf ymfVar = new ymf((byte) 15);
            iq2 iq2Var = new iq2((byte) 22, z);
            iq2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            iq2Var.c = d3hVar;
            iq2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            iq2Var.e = bool;
            iq2Var.f = bool;
            ymfVar.b = new q1h(iq2Var);
            Bitmap bitmap = n26Var.a;
            t2h.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            y4b y4bVar = new y4b((byte) 19, z);
            y4bVar.b = o0h.b;
            y4bVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            ymfVar.d = new y0h(y4bVar);
            ymfVar.c = this.e;
            drVar.e = new v6h(ymfVar);
            vsf.a(1, new bg1(eehVar, new rz(drVar, 0), j3hVar, eehVar.b(), (byte) 4));
        }
        ymf ymfVar2 = new ymf((byte) 8);
        ymfVar2.d = this.e;
        ymfVar2.b = d3hVar;
        ymfVar2.c = Boolean.valueOf(this.d);
        vsf.a(1, new ydh(this.h, new jzf(ymfVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        e8h e8hVar = this.n;
        short s = d3hVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (e8hVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (e8hVar.b.get() == -1 || elapsedRealtime3 - e8hVar.b.get() > 1800000) {
                e8hVar.a.i(new mmd(0, Arrays.asList(new ft7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new fl2((Object) e8hVar, elapsedRealtime3, (byte) 14));
            }
        }
    }
}
