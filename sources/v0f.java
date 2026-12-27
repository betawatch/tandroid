// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class v0f extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ v0f(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                c1f c1fVar = (c1f) eVar;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            c1fVar.B0();
                            break;
                        }
                    } else {
                        Activity parentActivity = c1fVar.getParentActivity();
                        i2 = ((e) c1fVar).currentAccount;
                        pxe.Y0(i2, c1fVar.getResourceProvider(), parentActivity);
                        break;
                    }
                } else {
                    c1fVar.finishFragment();
                    break;
                }
                break;
            default:
                hk2 hk2Var = (hk2) eVar;
                if (i != -1) {
                    if (i == 1) {
                        hk2Var.G0();
                        break;
                    }
                } else if (hk2Var.p0(true)) {
                    hk2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
