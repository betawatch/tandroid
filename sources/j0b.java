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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j0b(Object obj, long j, byte b) {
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
                m41.b0((m9b) obj).I(R.raw.stars_topup, ki6.M0(2131750170, null), ki6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((vbb) obj).I(R.raw.stars_topup, ki6.M0(2131750170, null), ki6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e f0 = vbb.f0(oj7.s1(((egb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    zlb zlbVar = zlb.H2;
                    if (zlbVar == null || !zlbVar.d) {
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
                cm7 cm7Var = ((pgb) obj).b;
                SQLiteDatabase sQLiteDatabase = cm7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    cm7Var.p(th, true);
                    return;
                }
            case 5:
                xjb xjbVar = (xjb) obj;
                Context context = xjbVar.getContext();
                dkb dkbVar = xjbVar.a0;
                e eVar = dkbVar.f1;
                int i2 = dkb.T1;
                dk.P(context, eVar, dkbVar.H0, new m12((Object) xjbVar, j, (byte) 12));
                return;
            case 6:
                zlb zlbVar2 = (zlb) obj;
                ulb ulbVar = zlbVar2.G;
                if (ulbVar != null) {
                    ulbVar.f(true);
                    zlbVar2.G = null;
                }
                qlb qlbVar = zlbVar2.y;
                ulb a = qlbVar != null ? qlbVar.a(j) : null;
                zlbVar2.G = a;
                if (a != null) {
                    zlbVar2.K = a.a;
                    zlbVar2.r.c();
                    mlb mlbVar = zlbVar2.i0;
                    boolean z = zlbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    mlbVar.setBackgroundColor(i);
                    zlbVar2.I.set(zlbVar2.G.c);
                    ulb ulbVar2 = zlbVar2.G;
                    zlbVar2.H = ulbVar2.b;
                    ulbVar2.e();
                    if (joa.o() > 1) {
                        bf6.e(360928);
                    }
                }
                zlbVar2.y = null;
                Activity activity = zlbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new ikb(zlbVar2, (byte) 6));
                    return;
                } else {
                    zlbVar2.p(true);
                    return;
                }
            case 7:
                q2c q2cVar = ((w2c) obj).a;
                if (q2cVar != null) {
                    q2cVar.p(j, false);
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
