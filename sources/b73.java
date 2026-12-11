// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b73 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pnb pnbVar = (pnb) obj;
                pnbVar.a = true;
                pnbVar.notifyDataSetChanged();
                break;
            case 1:
                kd6 kd6Var = (kd6) obj;
                if (kd6Var.P.isShowing()) {
                    kd6Var.f();
                    break;
                }
                break;
            case 2:
                wz8 wz8Var = (wz8) obj;
                ProfileActivity profileActivity = wz8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                wz8Var.a(false);
                wz8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        wz8Var.c();
                        break;
                    } else {
                        am.g3(new ok8(wz8Var, (byte) 22), 500L);
                        break;
                    }
                }
                break;
            default:
                ((mqc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pnb pnbVar = (pnb) obj;
                pnbVar.a = false;
                pnbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((kd6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((mqc) obj).f();
                break;
        }
    }
}
