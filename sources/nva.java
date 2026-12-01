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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nva(Object obj, long j, byte b) {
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
                p31.b0((l4b) obj).I(R.raw.stars_topup, ve6.M0(2131750172, null), ve6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                p31.b0((v6b) obj).I(R.raw.stars_topup, ve6.M0(2131750172, null), ve6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e d0 = v6b.d0(fg7.s1(((dbb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    ugb ugbVar = ugb.H2;
                    if (ugbVar == null || !ugbVar.d) {
                        Q.presentFragment(d0);
                        return;
                    }
                    lg0 lg0Var = new lg0();
                    lg0Var.a = true;
                    Q.showAsSheet(d0, lg0Var);
                    return;
                }
                return;
            case 4:
                vi7 vi7Var = ((obb) obj).b;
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
                teb tebVar = (teb) obj;
                Context context = tebVar.getContext();
                yeb yebVar = tebVar.a0;
                e eVar = yebVar.f1;
                int i2 = yeb.T1;
                ij.P(context, eVar, yebVar.H0, new u02((Object) tebVar, j, (byte) 11));
                return;
            case 6:
                ugb ugbVar2 = (ugb) obj;
                pgb pgbVar = ugbVar2.G;
                if (pgbVar != null) {
                    pgbVar.f(true);
                    ugbVar2.G = null;
                }
                lgb lgbVar = ugbVar2.y;
                pgb b2 = lgbVar != null ? lgbVar.b(j) : null;
                ugbVar2.G = b2;
                if (b2 != null) {
                    ugbVar2.K = b2.a;
                    ugbVar2.r.c();
                    hgb hgbVar = ugbVar2.i0;
                    boolean z = ugbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    hgbVar.setBackgroundColor(i);
                    ugbVar2.I.set(ugbVar2.G.c);
                    pgb pgbVar2 = ugbVar2.G;
                    ugbVar2.H = pgbVar2.b;
                    pgbVar2.e();
                    if (vja.o() > 1) {
                        mb6.e(360928);
                    }
                }
                ugbVar2.y = null;
                Activity activity = ugbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new dfb(ugbVar2, (byte) 6));
                    return;
                } else {
                    ugbVar2.p(true);
                    return;
                }
            case 7:
                gxb gxbVar = ((nxb) obj).a;
                if (gxbVar != null) {
                    gxbVar.C(j, false);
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
