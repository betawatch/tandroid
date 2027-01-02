// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mph extends ok6 {
    public boolean d;
    public final mai e;
    public final zog f;
    public final bhi h;
    public final cbi n;

    public mph(yn5 yn5Var, zog zogVar, bhi bhiVar) {
        super((byte) 1);
        this.d = true;
        c7i.i(yn5Var, "ImageLabelerOptions can not be null");
        this.f = zogVar;
        this.h = bhiVar;
        cla claVar = new cla((byte) 25);
        claVar.b = Float.valueOf(yn5Var.a);
        this.e = new mai(claVar);
        this.n = new cbi(ih7.c().b(), (byte) 1);
    }

    @Override // kq2
    public final synchronized void h() {
        this.f.zzb();
        bhi bhiVar = this.h;
        sq sqVar = new sq();
        sqVar.c = u5i.b;
        slg slgVar = new slg();
        slgVar.a = this.e;
        opg opgVar = xpg.f;
        Object[] objArr = {z5i.b};
        qji.a(1, objArr);
        slgVar.b = new psg(1, objArr);
        sqVar.d = new eai(slgVar);
        zlg.a(1, new zd1(bhiVar, new xy(sqVar, 0), f6i.e, bhiVar.b(), (byte) 4));
    }

    @Override // kq2
    public final synchronized void m() {
        this.f.zzc();
        this.d = true;
        bhi bhiVar = this.h;
        sq sqVar = new sq();
        sqVar.c = u5i.b;
        zlg.a(1, new zd1(bhiVar, new xy(sqVar, 0), f6i.d, bhiVar.b(), (byte) 4));
    }

    @Override // ok6
    public final Object v(tr5 tr5Var) {
        ArrayList e;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                e = this.f.e(tr5Var);
                w(z5i.b, tr5Var, elapsedRealtime);
                this.d = false;
            } catch (jh7 e2) {
                w(e2.a == 14 ? z5i.c : z5i.d, tr5Var, elapsedRealtime);
                throw e2;
            }
        }
        return e;
    }

    public final void w(z5i z5iVar, tr5 tr5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        bhi bhiVar = this.h;
        f6i f6iVar = f6i.b;
        bhiVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (bhiVar.c(f6iVar, elapsedRealtime2)) {
            bhiVar.i.put(f6iVar, Long.valueOf(elapsedRealtime2));
            sq sqVar = new sq();
            sqVar.c = u5i.b;
            mlf mlfVar = new mlf((byte) 26);
            ll2 ll2Var = new ll2((byte) 25, z);
            ll2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ll2Var.c = z5iVar;
            ll2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            ll2Var.e = bool;
            ll2Var.f = bool;
            mlfVar.b = new n4i(ll2Var);
            Bitmap bitmap = tr5Var.a;
            c7i.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            ubg ubgVar = new ubg((byte) 13, z);
            ubgVar.b = l3i.b;
            ubgVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            mlfVar.d = new v3i(ubgVar);
            mlfVar.c = this.e;
            sqVar.e = new t9i(mlfVar);
            zlg.a(1, new zd1(bhiVar, new xy(sqVar, 0), f6iVar, bhiVar.b(), (byte) 4));
        }
        mlf mlfVar2 = new mlf((byte) 20);
        mlfVar2.d = this.e;
        mlfVar2.b = z5iVar;
        mlfVar2.c = Boolean.valueOf(this.d);
        zlg.a(1, new vgi(this.h, new h2h(mlfVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        cbi cbiVar = this.n;
        short s = z5iVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (cbiVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (cbiVar.b.get() == -1 || elapsedRealtime3 - cbiVar.b.get() > 1800000) {
                cbiVar.a.i(new kre(0, Arrays.asList(new ah7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new mg2((Object) cbiVar, elapsedRealtime3, (byte) 14));
            }
        }
    }
}
