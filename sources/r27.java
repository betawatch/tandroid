// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r27 extends c37 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r27(qv0 qv0Var, qv0 qv0Var2, FrameLayout frameLayout, long j) {
        super(qv0Var2, frameLayout, j, true);
        this.F = qv0Var;
    }

    @Override // c37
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
                    aVar = ((e) ((qv0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                m02 m02Var = (m02) obj;
                v5b v5bVar = m02Var.Q1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        m02Var.v1.L.setText("");
                        break;
                    }
                } else if (v5bVar.getVisibility() != 4) {
                    v5bVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r27(m02 m02Var, e eVar, dy0 dy0Var, long j) {
        super(eVar, dy0Var, j, false);
        this.F = m02Var;
    }
}
