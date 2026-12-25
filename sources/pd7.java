// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pd7 extends be7 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd7(lx0 lx0Var, lx0 lx0Var2, FrameLayout frameLayout, long j) {
        super(lx0Var2, frameLayout, j, true);
        this.F = lx0Var;
    }

    @Override // be7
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
                    aVar = ((e) ((lx0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                r22 r22Var = (r22) obj;
                plb plbVar = r22Var.P1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        r22Var.u1.O.setText("");
                        break;
                    }
                } else if (plbVar.getVisibility() != 4) {
                    plbVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd7(r22 r22Var, e eVar, yz0 yz0Var, long j) {
        super(eVar, yz0Var, j, false);
        this.F = r22Var;
    }
}
