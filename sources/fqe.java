// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fqe extends no6 {
    public boolean d;
    public final gbf e;
    public final mpd f;
    public final whf h;
    public final wbf n;

    public fqe(yr5 yr5Var, mpd mpdVar, whf whfVar) {
        super((byte) 1);
        this.d = true;
        o5f.i(yr5Var, "ImageLabelerOptions can not be null");
        this.f = mpdVar;
        this.h = whfVar;
        zxe zxeVar = new zxe();
        zxeVar.a = Float.valueOf(yr5Var.a);
        this.e = new gbf(zxeVar);
        this.n = new wbf(mm7.c().b(), (byte) 1);
    }

    @Override // zs2
    public final synchronized void d() {
        this.f.zzb();
        whf whfVar = this.h;
        dq dqVar = new dq();
        dqVar.c = p6f.b;
        vec vecVar = new vec((byte) 19, false);
        vecVar.b = this.e;
        bqd bqdVar = mqd.f;
        Object[] objArr = {u6f.b};
        uef.a(1, objArr);
        vecVar.c = new etd(1, objArr);
        dqVar.d = new xaf(vecVar);
        kwb.c(1, new oe1(whfVar, new oy(dqVar, 0), a7f.e, whfVar.b(), (byte) 4));
    }

    @Override // zs2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        whf whfVar = this.h;
        dq dqVar = new dq();
        dqVar.c = p6f.b;
        kwb.c(1, new oe1(whfVar, new oy(dqVar, 0), a7f.d, whfVar.b(), (byte) 4));
    }

    @Override // no6
    public final Object h(wv5 wv5Var) {
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(wv5Var);
                i(u6f.b, wv5Var, elapsedRealtime);
                this.d = false;
            } catch (nm7 e) {
                i(e.a == 14 ? u6f.c : u6f.d, wv5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(u6f u6fVar, wv5 wv5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        whf whfVar = this.h;
        a7f a7fVar = a7f.b;
        whfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (whfVar.c(a7fVar, elapsedRealtime2)) {
            whfVar.i.put(a7fVar, Long.valueOf(elapsedRealtime2));
            dq dqVar = new dq();
            dqVar.c = p6f.b;
            z0e z0eVar = new z0e((byte) 9);
            ao2 ao2Var = new ao2((byte) 20, z);
            ao2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ao2Var.c = u6fVar;
            ao2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            ao2Var.e = bool;
            ao2Var.f = bool;
            z0eVar.b = new h5f(ao2Var);
            Bitmap bitmap = wv5Var.a;
            o5f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            yxa yxaVar = new yxa((byte) 18, z);
            yxaVar.b = f4f.b;
            yxaVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            z0eVar.d = new p4f(yxaVar);
            z0eVar.c = this.e;
            dqVar.e = new maf(z0eVar);
            kwb.c(1, new oe1(whfVar, new oy(dqVar, 0), a7fVar, whfVar.b(), (byte) 4));
        }
        z0e z0eVar2 = new z0e((byte) 2);
        z0eVar2.d = this.e;
        z0eVar2.b = u6fVar;
        z0eVar2.c = Boolean.valueOf(this.d);
        kwb.c(1, new qhf(this.h, new y2e(z0eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        wbf wbfVar = this.n;
        short s = u6fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (wbfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (wbfVar.b.get() == -1 || elapsedRealtime3 - wbfVar.b.get() > 1800000) {
                wbfVar.a.i(new wsb(0, Arrays.asList(new em7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new xi2(wbfVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
