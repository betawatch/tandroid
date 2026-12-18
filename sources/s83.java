// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s83 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mxb mxbVar = (mxb) obj;
                mxbVar.a = true;
                mxbVar.notifyDataSetChanged();
                break;
            case 1:
                pj6 pj6Var = (pj6) obj;
                if (pj6Var.S.isShowing()) {
                    pj6Var.g();
                    break;
                }
                break;
            case 2:
                w79 w79Var = (w79) obj;
                ProfileActivity profileActivity = w79Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                w79Var.a(false);
                w79Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        w79Var.c();
                        break;
                    } else {
                        cm.g3(new pr8(w79Var, (byte) 25), 500L);
                        break;
                    }
                }
                break;
            default:
                ((z2d) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mxb mxbVar = (mxb) obj;
                mxbVar.a = false;
                mxbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((pj6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((z2d) obj).f();
                break;
        }
    }
}
