// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tph extends sm6 {
    public boolean d;
    public final sai e;
    public final epg f;
    public final hhi h;
    public final ibi n;

    public tph(wp5 wp5Var, epg epgVar, hhi hhiVar) {
        super((byte) 1);
        this.d = true;
        z6i.i(wp5Var, "ImageLabelerOptions can not be null");
        this.f = epgVar;
        this.h = hhiVar;
        kig kigVar = new kig();
        kigVar.b = Float.valueOf(wp5Var.a);
        this.e = new sai(kigVar);
        this.n = new ibi(xj7.c().b(), (byte) 1);
    }

    @Override // gr2
    public final synchronized void h() {
        this.f.zzb();
        hhi hhiVar = this.h;
        sq sqVar = new sq();
        sqVar.c = b6i.b;
        mqg mqgVar = new mqg();
        mqgVar.a = this.e;
        upg upgVar = dqg.f;
        Object[] objArr = {g6i.b};
        khi.a(1, objArr);
        mqgVar.b = new wsg(1, objArr);
        sqVar.d = new kai(mqgVar);
        emg.a(1, new fe1(hhiVar, new yy(sqVar, 0), m6i.e, hhiVar.b(), (byte) 4));
    }

    @Override // gr2
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        hhi hhiVar = this.h;
        sq sqVar = new sq();
        sqVar.c = b6i.b;
        emg.a(1, new fe1(hhiVar, new yy(sqVar, 0), m6i.d, hhiVar.b(), (byte) 4));
    }

    @Override // sm6
    public final Object u(rt5 rt5Var) {
        ArrayList e;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                e = this.f.e(rt5Var);
                v(g6i.b, rt5Var, elapsedRealtime);
                this.d = false;
            } catch (yj7 e2) {
                v(e2.a == 14 ? g6i.c : g6i.d, rt5Var, elapsedRealtime);
                throw e2;
            }
        }
        return e;
    }

    public final void v(g6i g6iVar, rt5 rt5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        hhi hhiVar = this.h;
        m6i m6iVar = m6i.b;
        hhiVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (hhiVar.c(m6iVar, elapsedRealtime2)) {
            hhiVar.i.put(m6iVar, Long.valueOf(elapsedRealtime2));
            sq sqVar = new sq();
            sqVar.c = b6i.b;
            qqf qqfVar = new qqf((byte) 24);
            hm2 hm2Var = new hm2((byte) 25, z);
            hm2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            hm2Var.c = g6iVar;
            hm2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            hm2Var.e = bool;
            hm2Var.f = bool;
            qqfVar.b = new u4i(hm2Var);
            Bitmap bitmap = rt5Var.a;
            z6i.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            rpg rpgVar = new rpg((byte) 5);
            rpgVar.b = s3i.b;
            rpgVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            qqfVar.d = new c4i(rpgVar);
            qqfVar.c = this.e;
            sqVar.e = new z9i(qqfVar);
            emg.a(1, new fe1(hhiVar, new yy(sqVar, 0), m6iVar, hhiVar.b(), (byte) 4));
        }
        qqf qqfVar2 = new qqf((byte) 18);
        qqfVar2.d = this.e;
        qqfVar2.b = g6iVar;
        qqfVar2.c = Boolean.valueOf(this.d);
        emg.a(1, new bhi(this.h, new o2h(qqfVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        ibi ibiVar = this.n;
        short s = g6iVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (ibiVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (ibiVar.b.get() == -1 || elapsedRealtime3 - ibiVar.b.get() > 1800000) {
                ibiVar.a.i(new fre(0, Arrays.asList(new pj7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new hh2((Object) ibiVar, elapsedRealtime3, (byte) 14));
            }
        }
    }
}
