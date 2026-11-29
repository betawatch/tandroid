// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gga extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dha b;

    public /* synthetic */ gga(dha dhaVar, byte b) {
        this.a = b;
        this.b = dhaVar;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        z21 z21Var;
        byte b = this.a;
        dha dhaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    dhaVar.V0();
                    dhaVar.l2 = dhaVar.k2;
                }
                v31 v31Var = v31.x;
                if (v31Var != null && (z21Var = v31Var.e) != null && (z21Var.getParent() instanceof View) && ((View) v31.x.e.getParent()).getParent() == dhaVar.w1) {
                    v31.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    dhaVar.V0();
                    dhaVar.l2 = dhaVar.k2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    dhaVar.V0();
                    dhaVar.l2 = dhaVar.k2;
                    break;
                }
                break;
        }
    }
}
