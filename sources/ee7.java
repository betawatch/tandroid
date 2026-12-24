// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ee7 extends qe7 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee7(mx0 mx0Var, mx0 mx0Var2, FrameLayout frameLayout, long j) {
        super(mx0Var2, frameLayout, j, true);
        this.F = mx0Var;
    }

    @Override // qe7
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
                    aVar = ((e) ((mx0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                t22 t22Var = (t22) obj;
                omb ombVar = t22Var.P1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        t22Var.u1.O.setText("");
                        break;
                    }
                } else if (ombVar.getVisibility() != 4) {
                    ombVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee7(t22 t22Var, e eVar, zz0 zz0Var, long j) {
        super(eVar, zz0Var, j, false);
        this.F = t22Var;
    }
}
