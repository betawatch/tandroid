// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ qic e;
    public final /* synthetic */ long f;

    public /* synthetic */ ke(int i, long j, long j2, qic qicVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = qicVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        stb x73Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = c3b.v(i, false).m().amount;
                long j2 = this.c;
                qic qicVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    qicVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = pl.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            x73Var = null;
                        } else if (!S.hasShownSheet()) {
                            x73Var = S.getResourceProvider();
                        }
                        stb stbVar = x73Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new v4b(v0, stbVar, j2, 13, vh3.r(i, j4), new df(qicVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    x73Var = new x73();
                    stb stbVar2 = x73Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                ke keVar = new ke(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!c3b.v(i2, false).e) {
                    c3b v = c3b.v(i2, false);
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
