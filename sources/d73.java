// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d73 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tnb tnbVar = (tnb) obj;
                tnbVar.a = true;
                tnbVar.notifyDataSetChanged();
                break;
            case 1:
                ld6 ld6Var = (ld6) obj;
                if (ld6Var.P.isShowing()) {
                    ld6Var.g();
                    break;
                }
                break;
            case 2:
                g09 g09Var = (g09) obj;
                ProfileActivity profileActivity = g09Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                g09Var.a(false);
                g09Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        g09Var.c();
                        break;
                    } else {
                        bm.g3(new mk8(g09Var, (byte) 24), 500L);
                        break;
                    }
                }
                break;
            default:
                ((wqc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tnb tnbVar = (tnb) obj;
                tnbVar.a = false;
                tnbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((ld6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((wqc) obj).f();
                break;
        }
    }
}
