// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ gfc e;
    public final /* synthetic */ long f;

    public /* synthetic */ be(int i, long j, long j2, gfc gfcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = gfcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kqb g63Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = wza.v(i, false).m().amount;
                long j2 = this.c;
                gfc gfcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    gfcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = gl.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.q0().V0()) {
                        if (S == null) {
                            g63Var = null;
                        } else if (!S.hasShownSheet()) {
                            g63Var = S.getResourceProvider();
                        }
                        kqb kqbVar = g63Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new r1b(v0, kqbVar, j2, 13, fg3.r(i, j4), new ue(gfcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    g63Var = new g63();
                    kqb kqbVar2 = g63Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                be beVar = new be(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!wza.v(i2, false).e) {
                    wza v = wza.v(i2, false);
                    v.e = false;
                    v.n(beVar, false, true);
                    v.e = true;
                    break;
                } else {
                    beVar.run();
                    break;
                }
        }
    }
}
