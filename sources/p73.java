// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                lpb lpbVar = (lpb) obj;
                lpbVar.a = true;
                lpbVar.notifyDataSetChanged();
                break;
            case 1:
                je6 je6Var = (je6) obj;
                if (je6Var.P.isShowing()) {
                    je6Var.f();
                    break;
                }
                break;
            case 2:
                c19 c19Var = (c19) obj;
                ProfileActivity profileActivity = c19Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                c19Var.a(false);
                c19Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        c19Var.c();
                        break;
                    } else {
                        bm.g3(new hl8(c19Var, (byte) 24), 500L);
                        break;
                    }
                }
                break;
            default:
                ((psc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lpb lpbVar = (lpb) obj;
                lpbVar.a = false;
                lpbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((je6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((psc) obj).f();
                break;
        }
    }
}
