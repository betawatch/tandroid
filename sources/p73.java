// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class p73 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                apb apbVar = (apb) obj;
                apbVar.a = true;
                apbVar.notifyDataSetChanged();
                break;
            case 1:
                ge6 ge6Var = (ge6) obj;
                if (ge6Var.P.isShowing()) {
                    ge6Var.f();
                    break;
                }
                break;
            case 2:
                y09 y09Var = (y09) obj;
                ProfileActivity profileActivity = y09Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                y09Var.a(false);
                y09Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        y09Var.c();
                        break;
                    } else {
                        bm.g3(new dl8(y09Var, (byte) 24), 500L);
                        break;
                    }
                }
                break;
            default:
                ((fsc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                apb apbVar = (apb) obj;
                apbVar.a = false;
                apbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((ge6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((fsc) obj).f();
                break;
        }
    }
}
