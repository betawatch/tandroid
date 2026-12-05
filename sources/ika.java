// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ika extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fla b;

    public /* synthetic */ ika(fla flaVar, byte b) {
        this.a = b;
        this.b = flaVar;
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y21 y21Var;
        byte b = this.a;
        fla flaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    flaVar.P0();
                    flaVar.h2 = flaVar.g2;
                }
                u31 u31Var = u31.x;
                if (u31Var != null && (y21Var = u31Var.e) != null && (y21Var.getParent() instanceof View) && ((View) u31.x.e.getParent()).getParent() == flaVar.s1) {
                    u31.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    flaVar.P0();
                    flaVar.h2 = flaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    flaVar.P0();
                    flaVar.h2 = flaVar.g2;
                    break;
                }
                break;
        }
    }
}
