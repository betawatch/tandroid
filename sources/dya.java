// default package

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dya(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                h41.b0((c7b) obj).I(R.raw.stars_topup, fg6.M0(2131750173, null), fg6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                h41.b0((l9b) obj).I(R.raw.stars_topup, fg6.M0(2131750173, null), fg6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = l9b.e0(qh7.s1(((vdb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    kjb kjbVar = kjb.H2;
                    if (kjbVar == null || !kjbVar.d) {
                        Q.presentFragment(e0);
                        return;
                    }
                    eh0 eh0Var = new eh0();
                    eh0Var.a = true;
                    Q.showAsSheet(e0, eh0Var);
                    return;
                }
                return;
            case 4:
                gk7 gk7Var = ((heb) obj).b;
                SQLiteDatabase sQLiteDatabase = gk7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    gk7Var.p(th, true);
                    return;
                }
            case 5:
                jhb jhbVar = (jhb) obj;
                Context context = jhbVar.getContext();
                ohb ohbVar = jhbVar.a0;
                e eVar = ohbVar.f1;
                int i2 = ohb.T1;
                xj.P(context, eVar, ohbVar.H0, new m12((Object) jhbVar, j, (byte) 12));
                return;
            case 6:
                kjb kjbVar2 = (kjb) obj;
                fjb fjbVar = kjbVar2.G;
                if (fjbVar != null) {
                    fjbVar.f(true);
                    kjbVar2.G = null;
                }
                bjb bjbVar = kjbVar2.y;
                fjb a = bjbVar != null ? bjbVar.a(j) : null;
                kjbVar2.G = a;
                if (a != null) {
                    kjbVar2.K = a.a;
                    kjbVar2.r.c();
                    xib xibVar = kjbVar2.i0;
                    boolean z = kjbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    xibVar.setBackgroundColor(i);
                    kjbVar2.I.set(kjbVar2.G.c);
                    fjb fjbVar2 = kjbVar2.G;
                    kjbVar2.H = fjbVar2.b;
                    fjbVar2.e();
                    if (fma.o() > 1) {
                        wc6.e(360928);
                    }
                }
                kjbVar2.y = null;
                Activity activity = kjbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new thb(kjbVar2, (byte) 6));
                    return;
                } else {
                    kjbVar2.p(true);
                    return;
                }
            case 7:
                yzb yzbVar = ((e0c) obj).a;
                if (yzbVar != null) {
                    yzbVar.C(j, false);
                    return;
                }
                return;
            case 8:
                ((VideoPlayerHolderBase) obj).lambda$seekTo$11(j);
                return;
            default:
                z zVar = (z) obj;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }
}
