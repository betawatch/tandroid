// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tme extends wl6 {
    public boolean d = true;
    public final t7f e;
    public final zld f;
    public final ief g;
    public final i8f h;

    public tme(kp5 kp5Var, zld zldVar, ief iefVar) {
        x1f.i(kp5Var, "ImageLabelerOptions can not be null");
        this.f = zldVar;
        this.g = iefVar;
        zed zedVar = new zed((byte) 8);
        zedVar.b = Float.valueOf(kp5Var.a);
        this.e = new t7f(zedVar);
        this.h = new i8f(vj7.c().b(), (byte) 1);
    }

    @Override // ek7
    public final synchronized void b() {
        this.f.zzb();
        ief iefVar = this.g;
        dp dpVar = new dp();
        dpVar.c = d3f.b;
        qob qobVar = new qob((byte) 19, false);
        qobVar.b = this.e;
        omd omdVar = zmd.f;
        Object[] objArr = {i3f.b};
        dbf.a(1, objArr);
        qobVar.c = new spd(1, objArr);
        dpVar.d = new k7f(qobVar);
        psb.c(1, new rd1(iefVar, new px(dpVar, 0), o3f.e, iefVar.b(), (byte) 4));
    }

    @Override // ek7
    public final synchronized void c() {
        this.f.zzc();
        this.d = true;
        ief iefVar = this.g;
        dp dpVar = new dp();
        dpVar.c = d3f.b;
        psb.c(1, new rd1(iefVar, new px(dpVar, 0), o3f.d, iefVar.b(), (byte) 4));
    }

    @Override // wl6
    public final Object e(it5 it5Var) {
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(it5Var);
                f(i3f.b, it5Var, elapsedRealtime);
                this.d = false;
            } catch (wj7 e) {
                f(e.a == 14 ? i3f.c : i3f.d, it5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void f(i3f i3fVar, it5 it5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        ief iefVar = this.g;
        o3f o3fVar = o3f.b;
        iefVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (iefVar.c(o3fVar, elapsedRealtime2)) {
            iefVar.i.put(o3fVar, Long.valueOf(elapsedRealtime2));
            dp dpVar = new dp();
            dpVar.c = d3f.b;
            nxd nxdVar = new nxd((byte) 9);
            dn2 dn2Var = new dn2((byte) 20, z);
            dn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            dn2Var.c = i3fVar;
            dn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            dn2Var.e = bool;
            dn2Var.f = bool;
            nxdVar.b = new v1f(dn2Var);
            Bitmap bitmap = it5Var.a;
            x1f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            xhb xhbVar = new xhb((byte) 17, z);
            xhbVar.b = t0f.b;
            xhbVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            nxdVar.d = new d1f(xhbVar);
            nxdVar.c = this.e;
            dpVar.e = new z6f(nxdVar);
            psb.c(1, new rd1(iefVar, new px(dpVar, 0), o3fVar, iefVar.b(), (byte) 4));
        }
        nxd nxdVar2 = new nxd((byte) 2);
        nxdVar2.d = this.e;
        nxdVar2.b = i3fVar;
        nxdVar2.c = Boolean.valueOf(this.d);
        psb.c(1, new cef(this.g, new lzd(nxdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        i8f i8fVar = this.h;
        short s = i3fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (i8fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (i8fVar.b.get() == -1 || elapsedRealtime3 - i8fVar.b.get() > 1800000) {
                i8fVar.a.i(new npb(0, Arrays.asList(new nj7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(i8fVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
