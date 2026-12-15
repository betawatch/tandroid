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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h0b(Object obj, long j, byte b) {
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
                m41.b0((k9b) obj).I(R.raw.stars_topup, ii6.M0(2131750170, null), ii6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((tbb) obj).I(R.raw.stars_topup, ii6.M0(2131750170, null), ii6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e f0 = tbb.f0(mj7.s1(((cgb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    xlb xlbVar = xlb.H2;
                    if (xlbVar == null || !xlbVar.d) {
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
                am7 am7Var = ((ngb) obj).b;
                SQLiteDatabase sQLiteDatabase = am7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    am7Var.p(th, true);
                    return;
                }
            case 5:
                vjb vjbVar = (vjb) obj;
                Context context = vjbVar.getContext();
                bkb bkbVar = vjbVar.a0;
                e eVar = bkbVar.f1;
                int i2 = bkb.T1;
                dk.P(context, eVar, bkbVar.H0, new m12((Object) vjbVar, j, (byte) 12));
                return;
            case 6:
                xlb xlbVar2 = (xlb) obj;
                slb slbVar = xlbVar2.G;
                if (slbVar != null) {
                    slbVar.f(true);
                    xlbVar2.G = null;
                }
                olb olbVar = xlbVar2.y;
                slb a = olbVar != null ? olbVar.a(j) : null;
                xlbVar2.G = a;
                if (a != null) {
                    xlbVar2.K = a.a;
                    xlbVar2.r.c();
                    klb klbVar = xlbVar2.i0;
                    boolean z = xlbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    klbVar.setBackgroundColor(i);
                    xlbVar2.I.set(xlbVar2.G.c);
                    slb slbVar2 = xlbVar2.G;
                    xlbVar2.H = slbVar2.b;
                    slbVar2.e();
                    if (hoa.o() > 1) {
                        ze6.e(360928);
                    }
                }
                xlbVar2.y = null;
                Activity activity = xlbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new gkb(xlbVar2, (byte) 6));
                    return;
                } else {
                    xlbVar2.p(true);
                    return;
                }
            case 7:
                o2c o2cVar = ((u2c) obj).a;
                if (o2cVar != null) {
                    o2cVar.p(j, false);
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
