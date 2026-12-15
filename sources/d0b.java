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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d0b(Object obj, long j, byte b) {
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
                m41.b0((g9b) obj).I(R.raw.stars_topup, fi6.M0(2131750170, null), fi6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((pbb) obj).I(R.raw.stars_topup, fi6.M0(2131750170, null), fi6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e f0 = pbb.f0(ij7.s1(((yfb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    nlb nlbVar = nlb.H2;
                    if (nlbVar == null || !nlbVar.d) {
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
                wl7 wl7Var = ((jgb) obj).b;
                SQLiteDatabase sQLiteDatabase = wl7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    wl7Var.p(th, true);
                    return;
                }
            case 5:
                ljb ljbVar = (ljb) obj;
                Context context = ljbVar.getContext();
                rjb rjbVar = ljbVar.a0;
                e eVar = rjbVar.f1;
                int i2 = rjb.T1;
                dk.P(context, eVar, rjbVar.H0, new m12((Object) ljbVar, j, (byte) 12));
                return;
            case 6:
                nlb nlbVar2 = (nlb) obj;
                ilb ilbVar = nlbVar2.G;
                if (ilbVar != null) {
                    ilbVar.f(true);
                    nlbVar2.G = null;
                }
                elb elbVar = nlbVar2.y;
                ilb a = elbVar != null ? elbVar.a(j) : null;
                nlbVar2.G = a;
                if (a != null) {
                    nlbVar2.K = a.a;
                    nlbVar2.r.c();
                    alb albVar = nlbVar2.i0;
                    boolean z = nlbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    albVar.setBackgroundColor(i);
                    nlbVar2.I.set(nlbVar2.G.c);
                    ilb ilbVar2 = nlbVar2.G;
                    nlbVar2.H = ilbVar2.b;
                    ilbVar2.e();
                    if (doa.o() > 1) {
                        we6.e(360928);
                    }
                }
                nlbVar2.y = null;
                Activity activity = nlbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new wjb(nlbVar2, (byte) 6));
                    return;
                } else {
                    nlbVar2.p(true);
                    return;
                }
            case 7:
                e2c e2cVar = ((k2c) obj).a;
                if (e2cVar != null) {
                    e2cVar.p(j, false);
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
