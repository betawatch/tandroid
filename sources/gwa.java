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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gwa(Object obj, long j, byte b) {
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
                b41.b0((e5b) obj).I(R.raw.stars_topup, of6.M0(2131750172, null), of6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                b41.b0((o7b) obj).I(R.raw.stars_topup, of6.M0(2131750172, null), of6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = o7b.e0(yg7.s1(((wbb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    nhb nhbVar = nhb.H2;
                    if (nhbVar == null || !nhbVar.d) {
                        Q.presentFragment(e0);
                        return;
                    }
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    Q.showAsSheet(e0, yg0Var);
                    return;
                }
                return;
            case 4:
                oj7 oj7Var = ((hcb) obj).b;
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    oj7Var.p(th, true);
                    return;
                }
            case 5:
                mfb mfbVar = (mfb) obj;
                Context context = mfbVar.getContext();
                rfb rfbVar = mfbVar.a0;
                e eVar = rfbVar.f1;
                int i2 = rfb.T1;
                qj.P(context, eVar, rfbVar.H0, new h12((Object) mfbVar, j, (byte) 11));
                return;
            case 6:
                nhb nhbVar2 = (nhb) obj;
                ihb ihbVar = nhbVar2.G;
                if (ihbVar != null) {
                    ihbVar.f(true);
                    nhbVar2.G = null;
                }
                ehb ehbVar = nhbVar2.y;
                ihb b2 = ehbVar != null ? ehbVar.b(j) : null;
                nhbVar2.G = b2;
                if (b2 != null) {
                    nhbVar2.K = b2.a;
                    nhbVar2.r.c();
                    ahb ahbVar = nhbVar2.i0;
                    boolean z = nhbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    ahbVar.setBackgroundColor(i);
                    nhbVar2.I.set(nhbVar2.G.c);
                    ihb ihbVar2 = nhbVar2.G;
                    nhbVar2.H = ihbVar2.b;
                    ihbVar2.e();
                    if (lka.o() > 1) {
                        fc6.e(360928);
                    }
                }
                nhbVar2.y = null;
                Activity activity = nhbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new wfb(nhbVar2, (byte) 6));
                    return;
                } else {
                    nhbVar2.p(true);
                    return;
                }
            case 7:
                ayb aybVar = ((hyb) obj).a;
                if (aybVar != null) {
                    aybVar.C(j, false);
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
