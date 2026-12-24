// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb6 implements vd, rh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qb6 b;

    public /* synthetic */ bb6(qb6 qb6Var, byte b) {
        this.a = b;
        this.b = qb6Var;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        qb6 qb6Var = this.b;
        qb6Var.j1.getOnItemClickListener().e(i, view);
        if (qb6Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        qb6 qb6Var = this.b;
        switch (b) {
            case 0:
                qb6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                qb6Var.dismiss();
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                qb6Var.V0();
                break;
        }
    }
}
