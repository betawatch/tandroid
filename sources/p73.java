// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                npb npbVar = (npb) obj;
                npbVar.a = true;
                npbVar.notifyDataSetChanged();
                break;
            case 1:
                le6 le6Var = (le6) obj;
                if (le6Var.P.isShowing()) {
                    le6Var.f();
                    break;
                }
                break;
            case 2:
                e19 e19Var = (e19) obj;
                ProfileActivity profileActivity = e19Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                e19Var.a(false);
                e19Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        e19Var.c();
                        break;
                    } else {
                        bm.g3(new il8(e19Var, (byte) 25), 500L);
                        break;
                    }
                }
                break;
            default:
                ((rsc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                npb npbVar = (npb) obj;
                npbVar.a = false;
                npbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((le6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((rsc) obj).f();
                break;
        }
    }
}
