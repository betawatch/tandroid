// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b63 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gib gibVar = (gib) obj;
                gibVar.a = true;
                gibVar.notifyDataSetChanged();
                break;
            case 1:
                q96 q96Var = (q96) obj;
                if (q96Var.P.isShowing()) {
                    q96Var.g();
                    break;
                }
                break;
            case 2:
                nu8 nu8Var = (nu8) obj;
                ProfileActivity profileActivity = nu8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                nu8Var.a(false);
                nu8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        nu8Var.c();
                        break;
                    } else {
                        hm.d3(new aj8(nu8Var, (byte) 12), 500L);
                        break;
                    }
                }
                break;
            default:
                ((hlc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gib gibVar = (gib) obj;
                gibVar.a = false;
                gibVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((q96) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((hlc) obj).f();
                break;
        }
    }
}
