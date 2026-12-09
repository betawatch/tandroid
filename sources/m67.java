// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m67 extends x67 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m67(zv0 zv0Var, zv0 zv0Var2, FrameLayout frameLayout, long j) {
        super(zv0Var2, frameLayout, j, true);
        this.F = zv0Var;
    }

    @Override // x67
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
                    aVar = ((e) ((zv0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                x02 x02Var = (x02) obj;
                kbb kbbVar = x02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        x02Var.r1.L.setText("");
                        break;
                    }
                } else if (kbbVar.getVisibility() != 4) {
                    kbbVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m67(x02 x02Var, e eVar, my0 my0Var, long j) {
        super(eVar, my0Var, j, false);
        this.F = x02Var;
    }
}
