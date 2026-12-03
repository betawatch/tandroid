// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class sne extends rm6 {
    public boolean d;
    public final t8f e;
    public final zmd f;
    public final iff h;
    public final i9f n;

    public sne(fq5 fq5Var, zmd zmdVar, iff iffVar) {
        super((byte) 1);
        this.d = true;
        v2f.i(fq5Var, "ImageLabelerOptions can not be null");
        this.f = zmdVar;
        this.h = iffVar;
        m8f m8fVar = new m8f();
        m8fVar.a = Float.valueOf(fq5Var.a);
        this.e = new t8f(m8fVar);
        this.n = new i9f(pk7.c().b(), (byte) 1);
    }

    @Override // ps2
    public final synchronized void d() {
        this.f.zzb();
        iff iffVar = this.h;
        qp qpVar = new qp();
        qpVar.c = b4f.b;
        qib qibVar = new qib((byte) 21, false);
        qibVar.b = this.e;
        ond ondVar = znd.f;
        Object[] objArr = {g4f.b};
        dcf.a(1, objArr);
        qibVar.c = new sqd(1, objArr);
        qpVar.d = new j8f(qibVar);
        utb.c(1, new de1(iffVar, new dy(qpVar, 0), m4f.e, iffVar.b(), (byte) 4));
    }

    @Override // ps2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        iff iffVar = this.h;
        qp qpVar = new qp();
        qpVar.c = b4f.b;
        utb.c(1, new de1(iffVar, new dy(qpVar, 0), m4f.d, iffVar.b(), (byte) 4));
    }

    @Override // rm6
    public final Object h(du5 du5Var) {
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(du5Var);
                i(g4f.b, du5Var, elapsedRealtime);
                this.d = false;
            } catch (qk7 e) {
                i(e.a == 14 ? g4f.c : g4f.d, du5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void i(g4f g4fVar, du5 du5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        iff iffVar = this.h;
        m4f m4fVar = m4f.b;
        iffVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (iffVar.c(m4fVar, elapsedRealtime2)) {
            iffVar.i.put(m4fVar, Long.valueOf(elapsedRealtime2));
            qp qpVar = new qp();
            qpVar.c = b4f.b;
            nyd nydVar = new nyd((byte) 9);
            rn2 rn2Var = new rn2((byte) 20, z);
            rn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            rn2Var.c = g4fVar;
            rn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            rn2Var.e = bool;
            rn2Var.f = bool;
            nydVar.b = new t2f(rn2Var);
            Bitmap bitmap = du5Var.a;
            v2f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            jpb jpbVar = new jpb((byte) 15, z);
            jpbVar.b = r1f.b;
            jpbVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            nydVar.d = new b2f(jpbVar);
            nydVar.c = this.e;
            qpVar.e = new y7f(nydVar);
            utb.c(1, new de1(iffVar, new dy(qpVar, 0), m4fVar, iffVar.b(), (byte) 4));
        }
        nyd nydVar2 = new nyd((byte) 2);
        nydVar2.d = this.e;
        nydVar2.b = g4fVar;
        nydVar2.c = Boolean.valueOf(this.d);
        utb.c(1, new cff(this.h, new l0e(nydVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        i9f i9fVar = this.n;
        short s = g4fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (i9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (i9fVar.b.get() == -1 || elapsedRealtime3 - i9fVar.b.get() > 1800000) {
                i9fVar.a.i(new gqb(0, Arrays.asList(new hk7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(i9fVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
