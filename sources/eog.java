// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class eog extends wv6 {
    public boolean d;
    public final d9h e;
    public final nnf f;
    public final tfh h;
    public final t9h n;

    public eog(qy5 qy5Var, nnf nnfVar, tfh tfhVar) {
        super((byte) 1);
        this.d = true;
        g4h.i(qy5Var, "ImageLabelerOptions can not be null");
        this.f = nnfVar;
        this.h = tfhVar;
        tgf tgfVar = new tgf();
        tgfVar.b = Float.valueOf(qy5Var.a);
        this.e = new d9h(tgfVar);
        this.n = new t9h(bu7.c().b(), (byte) 1);
    }

    @Override // kv2
    public final synchronized void h() {
        this.f.zzb();
        tfh tfhVar = this.h;
        dr drVar = new dr();
        drVar.c = n4h.b;
        l8b l8bVar = new l8b((byte) 24, false);
        l8bVar.b = this.e;
        cof cofVar = lof.f;
        Object[] objArr = {s4h.b};
        kdh.a(1, objArr);
        l8bVar.c = new frf(1, objArr);
        drVar.d = new u8h(l8bVar);
        kuf.a(1, new cg1(tfhVar, new rz(drVar, 0), y4h.e, tfhVar.b(), (byte) 4));
    }

    @Override // kv2
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        tfh tfhVar = this.h;
        dr drVar = new dr();
        drVar.c = n4h.b;
        kuf.a(1, new cg1(tfhVar, new rz(drVar, 0), y4h.d, tfhVar.b(), (byte) 4));
    }

    @Override // wv6
    public final Object u(p26 p26Var) {
        ArrayList e;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                e = this.f.e(p26Var);
                v(s4h.b, p26Var, elapsedRealtime);
                this.d = false;
            } catch (cu7 e2) {
                v(e2.a == 14 ? s4h.c : s4h.d, p26Var, elapsedRealtime);
                throw e2;
            }
        }
        return e;
    }

    public final void v(s4h s4hVar, p26 p26Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        tfh tfhVar = this.h;
        y4h y4hVar = y4h.b;
        tfhVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (tfhVar.c(y4hVar, elapsedRealtime2)) {
            tfhVar.i.put(y4hVar, Long.valueOf(elapsedRealtime2));
            dr drVar = new dr();
            drVar.c = n4h.b;
            nof nofVar = new nof((byte) 15);
            jq2 jq2Var = new jq2((byte) 22, z);
            jq2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            jq2Var.c = s4hVar;
            jq2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            jq2Var.e = bool;
            jq2Var.f = bool;
            nofVar.b = new f3h(jq2Var);
            Bitmap bitmap = p26Var.a;
            g4h.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            x5b x5bVar = new x5b((byte) 19, z);
            x5bVar.b = d2h.b;
            x5bVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            nofVar.d = new n2h(x5bVar);
            nofVar.c = this.e;
            drVar.e = new k8h(nofVar);
            kuf.a(1, new cg1(tfhVar, new rz(drVar, 0), y4hVar, tfhVar.b(), (byte) 4));
        }
        nof nofVar2 = new nof((byte) 8);
        nofVar2.d = this.e;
        nofVar2.b = s4hVar;
        nofVar2.c = Boolean.valueOf(this.d);
        kuf.a(1, new nfh(this.h, new y0g(nofVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        t9h t9hVar = this.n;
        short s = s4hVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (t9hVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (t9hVar.b.get() == -1 || elapsedRealtime3 - t9hVar.b.get() > 1800000) {
                t9hVar.a.i(new vnd(0, Arrays.asList(new tt7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new gl2((Object) t9hVar, elapsedRealtime3, (byte) 14));
            }
        }
    }
}
