// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c57 extends n57 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c57(pv0 pv0Var, pv0 pv0Var2, FrameLayout frameLayout, long j) {
        super(pv0Var2, frameLayout, j, true);
        this.F = pv0Var;
    }

    @Override // n57
    public final void f(String str, boolean z, boolean z2) {
        a aVar;
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (!z2) {
                    super.f(str, z, z2);
                    break;
                } else {
                    aVar = ((e) ((pv0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                o02 o02Var = (o02) obj;
                gab gabVar = o02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        o02Var.r1.L.setText("");
                        break;
                    }
                } else if (gabVar.getVisibility() != 4) {
                    gabVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c57(o02 o02Var, e eVar, cy0 cy0Var, long j) {
        super(eVar, cy0Var, j, false);
        this.F = o02Var;
    }
}
