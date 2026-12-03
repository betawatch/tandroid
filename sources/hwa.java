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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hwa(Object obj, long j, byte b) {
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
                b41.b0((f5b) obj).I(R.raw.stars_topup, pf6.M0(2131750172, null), pf6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                b41.b0((p7b) obj).I(R.raw.stars_topup, pf6.M0(2131750172, null), pf6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = p7b.e0(zg7.s1(((xbb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    ohb ohbVar = ohb.H2;
                    if (ohbVar == null || !ohbVar.d) {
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
                pj7 pj7Var = ((icb) obj).b;
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    pj7Var.p(th, true);
                    return;
                }
            case 5:
                nfb nfbVar = (nfb) obj;
                Context context = nfbVar.getContext();
                sfb sfbVar = nfbVar.a0;
                e eVar = sfbVar.f1;
                int i2 = sfb.T1;
                qj.P(context, eVar, sfbVar.H0, new h12((Object) nfbVar, j, (byte) 11));
                return;
            case 6:
                ohb ohbVar2 = (ohb) obj;
                jhb jhbVar = ohbVar2.G;
                if (jhbVar != null) {
                    jhbVar.f(true);
                    ohbVar2.G = null;
                }
                fhb fhbVar = ohbVar2.y;
                jhb b2 = fhbVar != null ? fhbVar.b(j) : null;
                ohbVar2.G = b2;
                if (b2 != null) {
                    ohbVar2.K = b2.a;
                    ohbVar2.r.c();
                    bhb bhbVar = ohbVar2.i0;
                    boolean z = ohbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    bhbVar.setBackgroundColor(i);
                    ohbVar2.I.set(ohbVar2.G.c);
                    jhb jhbVar2 = ohbVar2.G;
                    ohbVar2.H = jhbVar2.b;
                    jhbVar2.e();
                    if (mka.o() > 1) {
                        gc6.e(360928);
                    }
                }
                ohbVar2.y = null;
                Activity activity = ohbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new xfb(ohbVar2, (byte) 6));
                    return;
                } else {
                    ohbVar2.p(true);
                    return;
                }
            case 7:
                byb bybVar = ((iyb) obj).a;
                if (bybVar != null) {
                    bybVar.C(j, false);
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
