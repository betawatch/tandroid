// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qle extends zk6 {
    public boolean d = true;
    public final q6f e;
    public final vkd f;
    public final fdf g;
    public final f7f h;

    public qle(oo5 oo5Var, vkd vkdVar, fdf fdfVar) {
        r0f.i(oo5Var, "ImageLabelerOptions can not be null");
        this.f = vkdVar;
        this.g = fdfVar;
        vud vudVar = new vud();
        vudVar.b = Float.valueOf(oo5Var.a);
        this.e = new q6f(vudVar);
        this.h = new f7f(ui7.c().b(), (byte) 1);
    }

    @Override // dj7
    public final synchronized void b() {
        this.f.zzb();
        fdf fdfVar = this.g;
        ep epVar = new ep();
        epVar.c = a2f.b;
        ylc ylcVar = new ylc((byte) 17, false);
        ylcVar.b = this.e;
        kld kldVar = vld.f;
        Object[] objArr = {f2f.b};
        z9f.a(1, objArr);
        ylcVar.c = new nod(1, objArr);
        epVar.d = new h6f(ylcVar);
        irb.c(1, new fd1(fdfVar, new qx(epVar, 0), l2f.e, fdfVar.b(), (byte) 3));
    }

    @Override // dj7
    public final synchronized void c() {
        this.f.zzc();
        this.d = true;
        fdf fdfVar = this.g;
        ep epVar = new ep();
        epVar.c = a2f.b;
        irb.c(1, new fd1(fdfVar, new qx(epVar, 0), l2f.d, fdfVar.b(), (byte) 3));
    }

    @Override // zk6
    public final Object e(ms5 ms5Var) {
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(ms5Var);
                f(f2f.b, ms5Var, elapsedRealtime);
                this.d = false;
            } catch (vi7 e) {
                f(e.a == 14 ? f2f.c : f2f.d, ms5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void f(f2f f2fVar, ms5 ms5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        fdf fdfVar = this.g;
        l2f l2fVar = l2f.b;
        fdfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (fdfVar.c(l2fVar, elapsedRealtime2)) {
            fdfVar.i.put(l2fVar, Long.valueOf(elapsedRealtime2));
            ep epVar = new ep();
            epVar.c = a2f.b;
            jwd jwdVar = new jwd((byte) 9);
            km2 km2Var = new km2((byte) 20, z);
            km2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            km2Var.c = f2fVar;
            km2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            km2Var.e = bool;
            km2Var.f = bool;
            jwdVar.b = new s0f(km2Var);
            Bitmap bitmap = ms5Var.a;
            r0f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            gbb gbbVar = new gbb((byte) 18, z);
            gbbVar.b = qze.b;
            gbbVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            jwdVar.d = new a0f(gbbVar);
            jwdVar.c = this.e;
            epVar.e = new w5f(jwdVar);
            irb.c(1, new fd1(fdfVar, new qx(epVar, 0), l2fVar, fdfVar.b(), (byte) 3));
        }
        jwd jwdVar2 = new jwd((byte) 2);
        jwdVar2.d = this.e;
        jwdVar2.b = f2fVar;
        jwdVar2.c = Boolean.valueOf(this.d);
        irb.c(1, new zcf(this.g, new iyd(jwdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        f7f f7fVar = this.h;
        short s = f2fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (f7fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (f7fVar.b.get() == -1 || elapsedRealtime3 - f7fVar.b.get() > 1800000) {
                f7fVar.a.i(new fob(0, Arrays.asList(new mi7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ih2((Object) f7fVar, elapsedRealtime3, (byte) 10));
            }
        }
    }
}
