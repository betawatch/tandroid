// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m93 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                byb bybVar = (byb) obj;
                bybVar.a = true;
                bybVar.notifyDataSetChanged();
                break;
            case 1:
                qk6 qk6Var = (qk6) obj;
                if (qk6Var.S.isShowing()) {
                    qk6Var.f();
                    break;
                }
                break;
            case 2:
                f89 f89Var = (f89) obj;
                ProfileActivity profileActivity = f89Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                byte b2 = 0;
                f89Var.a(false);
                f89Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        f89Var.c();
                        break;
                    } else {
                        an.i3(new e89(f89Var, b2), 500L);
                        break;
                    }
                }
                break;
            default:
                ((ane) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                byb bybVar = (byb) obj;
                bybVar.a = false;
                bybVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((qk6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((ane) obj).f();
                break;
        }
    }
}
