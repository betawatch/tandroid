// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                blb blbVar = (blb) obj;
                blbVar.a = true;
                blbVar.notifyDataSetChanged();
                break;
            case 1:
                pb6 pb6Var = (pb6) obj;
                if (pb6Var.P.isShowing()) {
                    pb6Var.h();
                    break;
                }
                break;
            case 2:
                hx8 hx8Var = (hx8) obj;
                ProfileActivity profileActivity = hx8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                hx8Var.a(false);
                hx8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        hx8Var.c();
                        break;
                    } else {
                        ol.e3(new qj8(hx8Var, (byte) 14), 500L);
                        break;
                    }
                }
                break;
            default:
                ((foc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                blb blbVar = (blb) obj;
                blbVar.a = false;
                blbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((pb6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((foc) obj).f();
                break;
        }
    }
}
