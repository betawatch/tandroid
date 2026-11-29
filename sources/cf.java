// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ rfc e;
    public final /* synthetic */ long f;

    public /* synthetic */ cf(int i, long j, long j2, rfc rfcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = rfcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wqb f73Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = e0b.v(i, false).m().amount;
                long j2 = this.c;
                rfc rfcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    rfcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity u0 = hm.u0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            f73Var = null;
                        } else if (!S.hasShownSheet()) {
                            f73Var = S.getResourceProvider();
                        }
                        wqb wqbVar = f73Var;
                        if (u0 == null) {
                            long j4 = this.d;
                            new x1b(u0, wqbVar, j2, 13, fh3.r(i, j4), new wf(rfcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    f73Var = new f73();
                    wqb wqbVar2 = f73Var;
                    if (u0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                cf cfVar = new cf(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!e0b.v(i2, false).e) {
                    e0b v = e0b.v(i2, false);
                    v.e = false;
                    v.n(cfVar, false, true);
                    v.e = true;
                    break;
                } else {
                    cfVar.run();
                    break;
                }
        }
    }
}
