// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nhd extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ nhd(e eVar, byte b) {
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
                thd thdVar = (thd) eVar;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            thdVar.B0();
                            break;
                        }
                    } else {
                        Activity parentActivity = thdVar.getParentActivity();
                        i2 = ((e) thdVar).currentAccount;
                        ied.W0(i2, thdVar.getResourceProvider(), parentActivity);
                        break;
                    }
                } else {
                    thdVar.finishFragment();
                    break;
                }
                break;
            default:
                qk2 qk2Var = (qk2) eVar;
                if (i != -1) {
                    if (i == 1) {
                        qk2Var.G0();
                        break;
                    }
                } else if (qk2Var.o0(true)) {
                    qk2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
