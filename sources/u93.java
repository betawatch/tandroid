// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u93 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iyb iybVar = (iyb) obj;
                iybVar.a = true;
                iybVar.notifyDataSetChanged();
                break;
            case 1:
                wk6 wk6Var = (wk6) obj;
                if (wk6Var.S.isShowing()) {
                    wk6Var.g();
                    break;
                }
                break;
            case 2:
                j89 j89Var = (j89) obj;
                ProfileActivity profileActivity = j89Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                j89Var.a(false);
                j89Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        j89Var.c();
                        break;
                    } else {
                        cn.h3(new s69(j89Var, (byte) 2), 500L);
                        break;
                    }
                }
                break;
            default:
                ((y3d) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iyb iybVar = (iyb) obj;
                iybVar.a = false;
                iybVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((wk6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((y3d) obj).f();
                break;
        }
    }
}
