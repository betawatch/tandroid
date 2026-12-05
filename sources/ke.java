// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ fkc e;
    public final /* synthetic */ long f;

    public /* synthetic */ ke(int i, long j, long j2, fkc fkcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = fkcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        hvb w73Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = o4b.v(i, false).m().amount;
                long j2 = this.c;
                fkc fkcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    fkcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = pl.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            w73Var = null;
                        } else if (!S.hasShownSheet()) {
                            w73Var = S.getResourceProvider();
                        }
                        hvb hvbVar = w73Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new h6b(v0, hvbVar, j2, 13, uh3.r(i, j4), new df(fkcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    w73Var = new w73();
                    hvb hvbVar2 = w73Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                ke keVar = new ke(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!o4b.v(i2, false).e) {
                    o4b v = o4b.v(i2, false);
                    v.e = false;
                    v.n(keVar, false, true);
                    v.e = true;
                    break;
                } else {
                    keVar.run();
                    break;
                }
        }
    }
}
