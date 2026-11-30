// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ngc e;
    public final /* synthetic */ long f;

    public /* synthetic */ ce(int i, long j, long j2, ngc ngcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = ngcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        trb j63Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = e1b.v(i, false).m().amount;
                long j2 = this.c;
                ngc ngcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    ngcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = hl.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            j63Var = null;
                        } else if (!S.hasShownSheet()) {
                            j63Var = S.getResourceProvider();
                        }
                        trb trbVar = j63Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new x2b(v0, trbVar, j2, 13, ig3.r(i, j4), new ve(ngcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    j63Var = new j63();
                    trb trbVar2 = j63Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                ce ceVar = new ce(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!e1b.v(i2, false).e) {
                    e1b v = e1b.v(i2, false);
                    v.e = false;
                    v.n(ceVar, false, true);
                    v.e = true;
                    break;
                } else {
                    ceVar.run();
                    break;
                }
        }
    }
}
