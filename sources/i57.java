// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i57 extends t57 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i57(uv0 uv0Var, uv0 uv0Var2, FrameLayout frameLayout, long j) {
        super(uv0Var2, frameLayout, j, true);
        this.F = uv0Var;
    }

    @Override // t57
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
                    aVar = ((e) ((uv0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                t02 t02Var = (t02) obj;
                pab pabVar = t02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        t02Var.r1.L.setText("");
                        break;
                    }
                } else if (pabVar.getVisibility() != 4) {
                    pabVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i57(t02 t02Var, e eVar, hy0 hy0Var, long j) {
        super(eVar, hy0Var, j, false);
        this.F = t02Var;
    }
}
