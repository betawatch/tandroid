// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ shc e;
    public final /* synthetic */ long f;

    public /* synthetic */ be(int i, long j, long j2, shc shcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = shcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ysb d73Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = i2b.v(i, false).m().amount;
                long j2 = this.c;
                shc shcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    shcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = gl.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            d73Var = null;
                        } else if (!S.hasShownSheet()) {
                            d73Var = S.getResourceProvider();
                        }
                        ysb ysbVar = d73Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new b4b(v0, ysbVar, j2, 13, bh3.r(i, j4), new ue(shcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    d73Var = new d73();
                    ysb ysbVar2 = d73Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                be beVar = new be(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!i2b.v(i2, false).e) {
                    i2b v = i2b.v(i2, false);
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
