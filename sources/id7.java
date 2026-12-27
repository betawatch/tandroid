// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class id7 extends ud7 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id7(hx0 hx0Var, hx0 hx0Var2, FrameLayout frameLayout, long j) {
        super(hx0Var2, frameLayout, j, true);
        this.F = hx0Var;
    }

    @Override // ud7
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
                    aVar = ((e) ((hx0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                l22 l22Var = (l22) obj;
                ilb ilbVar = l22Var.P1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        l22Var.u1.O.setText("");
                        break;
                    }
                } else if (ilbVar.getVisibility() != 4) {
                    ilbVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id7(l22 l22Var, e eVar, uz0 uz0Var, long j) {
        super(eVar, uz0Var, j, false);
        this.F = l22Var;
    }
}
