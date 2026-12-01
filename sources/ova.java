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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ova implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ova(Object obj, long j, byte b) {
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
                p31.b0((m4b) obj).I(R.raw.stars_topup, ue6.M0(2131750172, null), ue6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                p31.b0((w6b) obj).I(R.raw.stars_topup, ue6.M0(2131750172, null), ue6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = w6b.e0(fg7.s1(((ebb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    vgb vgbVar = vgb.H2;
                    if (vgbVar == null || !vgbVar.d) {
                        Q.presentFragment(e0);
                        return;
                    }
                    lg0 lg0Var = new lg0();
                    lg0Var.a = true;
                    Q.showAsSheet(e0, lg0Var);
                    return;
                }
                return;
            case 4:
                vi7 vi7Var = ((qbb) obj).b;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    vi7Var.p(th, true);
                    return;
                }
            case 5:
                ueb uebVar = (ueb) obj;
                Context context = uebVar.getContext();
                zeb zebVar = uebVar.a0;
                e eVar = zebVar.f1;
                int i2 = zeb.T1;
                ij.P(context, eVar, zebVar.H0, new u02((Object) uebVar, j, (byte) 11));
                return;
            case 6:
                vgb vgbVar2 = (vgb) obj;
                qgb qgbVar = vgbVar2.G;
                if (qgbVar != null) {
                    qgbVar.f(true);
                    vgbVar2.G = null;
                }
                mgb mgbVar = vgbVar2.y;
                qgb b2 = mgbVar != null ? mgbVar.b(j) : null;
                vgbVar2.G = b2;
                if (b2 != null) {
                    vgbVar2.K = b2.a;
                    vgbVar2.r.c();
                    igb igbVar = vgbVar2.i0;
                    boolean z = vgbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    igbVar.setBackgroundColor(i);
                    vgbVar2.I.set(vgbVar2.G.c);
                    qgb qgbVar2 = vgbVar2.G;
                    vgbVar2.H = qgbVar2.b;
                    qgbVar2.e();
                    if (wja.o() > 1) {
                        mb6.e(360928);
                    }
                }
                vgbVar2.y = null;
                Activity activity = vgbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new efb(vgbVar2, (byte) 6));
                    return;
                } else {
                    vgbVar2.p(true);
                    return;
                }
            case 7:
                jxb jxbVar = ((pxb) obj).a;
                if (jxbVar != null) {
                    jxbVar.C(j, false);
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
