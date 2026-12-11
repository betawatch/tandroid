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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class tya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tya(Object obj, long j, byte b) {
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
                m41.b0((t7b) obj).I(R.raw.stars_topup, jh6.M0(2131750174, null), jh6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((cab) obj).I(R.raw.stars_topup, jh6.M0(2131750174, null), jh6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e f0 = cab.f0(li7.s1(((meb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    bkb bkbVar = bkb.H2;
                    if (bkbVar == null || !bkbVar.d) {
                        Q.presentFragment(f0);
                        return;
                    }
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(f0, kh0Var);
                    return;
                }
                return;
            case 4:
                zk7 zk7Var = ((xeb) obj).b;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    zk7Var.p(th, true);
                    return;
                }
            case 5:
                zhb zhbVar = (zhb) obj;
                Context context = zhbVar.getContext();
                eib eibVar = zhbVar.a0;
                e eVar = eibVar.f1;
                int i2 = eib.T1;
                ck.P(context, eVar, eibVar.H0, new m12((Object) zhbVar, j, (byte) 12));
                return;
            case 6:
                bkb bkbVar2 = (bkb) obj;
                wjb wjbVar = bkbVar2.G;
                if (wjbVar != null) {
                    wjbVar.f(true);
                    bkbVar2.G = null;
                }
                sjb sjbVar = bkbVar2.y;
                wjb a = sjbVar != null ? sjbVar.a(j) : null;
                bkbVar2.G = a;
                if (a != null) {
                    bkbVar2.K = a.a;
                    bkbVar2.r.c();
                    ojb ojbVar = bkbVar2.i0;
                    boolean z = bkbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    ojbVar.setBackgroundColor(i);
                    bkbVar2.I.set(bkbVar2.G.c);
                    wjb wjbVar2 = bkbVar2.G;
                    bkbVar2.H = wjbVar2.b;
                    wjbVar2.e();
                    if (uma.o() > 1) {
                        ae6.e(360928);
                    }
                }
                bkbVar2.y = null;
                Activity activity = bkbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new jib(bkbVar2, (byte) 6));
                    return;
                } else {
                    bkbVar2.p(true);
                    return;
                }
            case 7:
                n0c n0cVar = ((t0c) obj).a;
                if (n0cVar != null) {
                    n0cVar.B(j, false);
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
