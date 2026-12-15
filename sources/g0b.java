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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g0b(Object obj, long j, byte b) {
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
                m41.b0((j9b) obj).I(R.raw.stars_topup, hi6.M0(2131750170, null), hi6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((sbb) obj).I(R.raw.stars_topup, hi6.M0(2131750170, null), hi6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e f0 = sbb.f0(lj7.s1(((bgb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    ulb ulbVar = ulb.H2;
                    if (ulbVar == null || !ulbVar.d) {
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
                zl7 zl7Var = ((mgb) obj).b;
                SQLiteDatabase sQLiteDatabase = zl7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    zl7Var.p(th, true);
                    return;
                }
            case 5:
                sjb sjbVar = (sjb) obj;
                Context context = sjbVar.getContext();
                yjb yjbVar = sjbVar.a0;
                e eVar = yjbVar.f1;
                int i2 = yjb.T1;
                dk.P(context, eVar, yjbVar.H0, new m12((Object) sjbVar, j, (byte) 12));
                return;
            case 6:
                ulb ulbVar2 = (ulb) obj;
                plb plbVar = ulbVar2.G;
                if (plbVar != null) {
                    plbVar.f(true);
                    ulbVar2.G = null;
                }
                llb llbVar = ulbVar2.y;
                plb a = llbVar != null ? llbVar.a(j) : null;
                ulbVar2.G = a;
                if (a != null) {
                    ulbVar2.K = a.a;
                    ulbVar2.r.c();
                    hlb hlbVar = ulbVar2.i0;
                    boolean z = ulbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    hlbVar.setBackgroundColor(i);
                    ulbVar2.I.set(ulbVar2.G.c);
                    plb plbVar2 = ulbVar2.G;
                    ulbVar2.H = plbVar2.b;
                    plbVar2.e();
                    if (goa.o() > 1) {
                        ye6.e(360928);
                    }
                }
                ulbVar2.y = null;
                Activity activity = ulbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new dkb(ulbVar2, (byte) 6));
                    return;
                } else {
                    ulbVar2.p(true);
                    return;
                }
            case 7:
                m2c m2cVar = ((s2c) obj).a;
                if (m2cVar != null) {
                    m2cVar.p(j, false);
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
