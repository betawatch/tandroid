// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                hpb hpbVar = (hpb) obj;
                hpbVar.a = true;
                hpbVar.notifyDataSetChanged();
                break;
            case 1:
                ie6 ie6Var = (ie6) obj;
                if (ie6Var.P.isShowing()) {
                    ie6Var.f();
                    break;
                }
                break;
            case 2:
                b19 b19Var = (b19) obj;
                ProfileActivity profileActivity = b19Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                b19Var.a(false);
                b19Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        b19Var.c();
                        break;
                    } else {
                        bm.g3(new gl8(b19Var, (byte) 24), 500L);
                        break;
                    }
                }
                break;
            default:
                ((nsc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hpb hpbVar = (hpb) obj;
                hpbVar.a = false;
                hpbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((ie6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((nsc) obj).f();
                break;
        }
    }
}
