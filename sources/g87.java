// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g87 extends q87 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g87(hw0 hw0Var, hw0 hw0Var2, FrameLayout frameLayout, long j) {
        super(hw0Var2, frameLayout, j, true);
        this.F = hw0Var;
    }

    @Override // q87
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
                    aVar = ((e) ((hw0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                s02 s02Var = (s02) obj;
                scb scbVar = s02Var.P1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        s02Var.u1.O.setText("");
                        break;
                    }
                } else if (scbVar.getVisibility() != 4) {
                    scbVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g87(s02 s02Var, e eVar, uy0 uy0Var, long j) {
        super(eVar, uy0Var, j, false);
        this.F = s02Var;
    }
}
