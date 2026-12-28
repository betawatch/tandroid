// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r63 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                knb knbVar = (knb) obj;
                knbVar.a = true;
                knbVar.notifyDataSetChanged();
                break;
            case 1:
                ne6 ne6Var = (ne6) obj;
                if (ne6Var.S.isShowing()) {
                    ne6Var.g();
                    break;
                }
                break;
            case 2:
                k09 k09Var = (k09) obj;
                ProfileActivity profileActivity = k09Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                k09Var.a(false);
                k09Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        k09Var.c();
                        break;
                    } else {
                        nm.i3(new qy8(k09Var, (byte) 3), 500L);
                        break;
                    }
                }
                break;
            default:
                ((dff) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                knb knbVar = (knb) obj;
                knbVar.a = false;
                knbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((ne6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((dff) obj).f();
                break;
        }
    }
}
