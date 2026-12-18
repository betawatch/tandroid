// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rc7 extends cd7 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc7(nw0 nw0Var, nw0 nw0Var2, FrameLayout frameLayout, long j) {
        super(nw0Var2, frameLayout, j, true);
        this.F = nw0Var;
    }

    @Override // cd7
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
                    aVar = ((e) ((nw0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                w12 w12Var = (w12) obj;
                rkb rkbVar = w12Var.P1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        w12Var.u1.O.setText("");
                        break;
                    }
                } else if (rkbVar.getVisibility() != 4) {
                    rkbVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc7(w12 w12Var, e eVar, az0 az0Var, long j) {
        super(eVar, az0Var, j, false);
        this.F = w12Var;
    }
}
