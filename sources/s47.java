// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class s47 extends d57 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s47(pv0 pv0Var, pv0 pv0Var2, FrameLayout frameLayout, long j) {
        super(pv0Var2, frameLayout, j, true);
        this.F = pv0Var;
    }

    @Override // d57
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
                p02 p02Var = (p02) obj;
                t8b t8bVar = p02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        p02Var.r1.L.setText("");
                        break;
                    }
                } else if (t8bVar.getVisibility() != 4) {
                    t8bVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s47(p02 p02Var, e eVar, cy0 cy0Var, long j) {
        super(eVar, cy0Var, j, false);
        this.F = p02Var;
    }
}
