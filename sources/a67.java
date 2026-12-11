// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a67 extends l67 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a67(zv0 zv0Var, zv0 zv0Var2, FrameLayout frameLayout, long j) {
        super(zv0Var2, frameLayout, j, true);
        this.F = zv0Var;
    }

    @Override // l67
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
                u02 u02Var = (u02) obj;
                gbb gbbVar = u02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        u02Var.r1.L.setText("");
                        break;
                    }
                } else if (gbbVar.getVisibility() != 4) {
                    gbbVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a67(u02 u02Var, e eVar, my0 my0Var, long j) {
        super(eVar, my0Var, j, false);
        this.F = u02Var;
    }
}
