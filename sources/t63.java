// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t63 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pmb pmbVar = (pmb) obj;
                pmbVar.a = true;
                pmbVar.notifyDataSetChanged();
                break;
            case 1:
                bc6 bc6Var = (bc6) obj;
                if (bc6Var.P.isShowing()) {
                    bc6Var.g();
                    break;
                }
                break;
            case 2:
                oy8 oy8Var = (oy8) obj;
                ProfileActivity profileActivity = oy8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                oy8Var.a(false);
                oy8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        oy8Var.c();
                        break;
                    } else {
                        pl.f3(new vj8(oy8Var, (byte) 19), 500L);
                        break;
                    }
                }
                break;
            default:
                ((vpc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pmb pmbVar = (pmb) obj;
                pmbVar.a = false;
                pmbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((bc6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((vpc) obj).f();
                break;
        }
    }
}
