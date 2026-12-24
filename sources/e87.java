// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class e87 extends p87 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e87(vv0 vv0Var, vv0 vv0Var2, FrameLayout frameLayout, long j) {
        super(vv0Var2, frameLayout, j, true);
        this.F = vv0Var;
    }

    @Override // p87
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
                    aVar = ((e) ((vv0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                n02 n02Var = (n02) obj;
                teb tebVar = n02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        n02Var.r1.L.setText("");
                        break;
                    }
                } else if (tebVar.getVisibility() != 4) {
                    tebVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e87(n02 n02Var, e eVar, iy0 iy0Var, long j) {
        super(eVar, iy0Var, j, false);
        this.F = n02Var;
    }
}
