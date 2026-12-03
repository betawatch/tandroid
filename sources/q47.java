// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q47 extends b57 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q47(ov0 ov0Var, ov0 ov0Var2, FrameLayout frameLayout, long j) {
        super(ov0Var2, frameLayout, j, true);
        this.F = ov0Var;
    }

    @Override // b57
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
                    aVar = ((e) ((ov0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                o02 o02Var = (o02) obj;
                s8b s8bVar = o02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        o02Var.r1.L.setText("");
                        break;
                    }
                } else if (s8bVar.getVisibility() != 4) {
                    s8bVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q47(o02 o02Var, e eVar, by0 by0Var, long j) {
        super(eVar, by0Var, j, false);
        this.F = o02Var;
    }
}
