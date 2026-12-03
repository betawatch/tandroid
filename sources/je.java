// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ pic e;
    public final /* synthetic */ long f;

    public /* synthetic */ je(int i, long j, long j2, pic picVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = picVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        rtb w73Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = b3b.v(i, false).m().amount;
                long j2 = this.c;
                pic picVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    picVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = ol.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            w73Var = null;
                        } else if (!S.hasShownSheet()) {
                            w73Var = S.getResourceProvider();
                        }
                        rtb rtbVar = w73Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new u4b(v0, rtbVar, j2, 13, uh3.r(i, j4), new cf(picVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    w73Var = new w73();
                    rtb rtbVar2 = w73Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                je jeVar = new je(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!b3b.v(i2, false).e) {
                    b3b v = b3b.v(i2, false);
                    v.e = false;
                    v.n(jeVar, false, true);
                    v.e = true;
                    break;
                } else {
                    jeVar.run();
                    break;
                }
        }
    }
}
