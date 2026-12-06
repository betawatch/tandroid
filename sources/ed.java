// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd b;

    public /* synthetic */ ed(wd wdVar, byte b) {
        this.a = b;
        this.b = wdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wd wdVar = this.b;
        switch (b) {
            case 0:
                wdVar.dismiss();
                break;
            case 1:
                wdVar.e();
                break;
            case 2:
                if (wdVar.p1) {
                    wdVar.p1 = false;
                    ul.r(wdVar.q1);
                    wdVar.a(wdVar.i1);
                    break;
                }
                break;
            case 3:
                wdVar.n1 = true;
                if (wdVar.l1 && wdVar.m1) {
                    wdVar.e();
                    break;
                }
                break;
            case 4:
                if (!wdVar.isShowing()) {
                    try {
                        wdVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                try {
                    wdVar.dismiss();
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 6:
                wdVar.dismiss();
                break;
            case 7:
                wdVar.dismiss();
                break;
            case 8:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    wdVar.dismiss();
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            default:
                wdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    z31 Q = h41.b0(S).Q(R.raw.error, 36, fg6.M0(2131748296, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
