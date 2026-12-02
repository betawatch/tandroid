// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                clb clbVar = (clb) obj;
                clbVar.a = true;
                clbVar.notifyDataSetChanged();
                break;
            case 1:
                qb6 qb6Var = (qb6) obj;
                if (qb6Var.P.isShowing()) {
                    qb6Var.h();
                    break;
                }
                break;
            case 2:
                ix8 ix8Var = (ix8) obj;
                ProfileActivity profileActivity = ix8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                ix8Var.a(false);
                ix8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        ix8Var.c();
                        break;
                    } else {
                        ol.e3(new rj8(ix8Var, (byte) 14), 500L);
                        break;
                    }
                }
                break;
            default:
                ((goc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                clb clbVar = (clb) obj;
                clbVar.a = false;
                clbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((qb6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((goc) obj).f();
                break;
        }
    }
}
