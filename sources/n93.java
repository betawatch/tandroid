// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n93 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                izb izbVar = (izb) obj;
                izbVar.a = true;
                izbVar.notifyDataSetChanged();
                break;
            case 1:
                sk6 sk6Var = (sk6) obj;
                if (sk6Var.S.isShowing()) {
                    sk6Var.f();
                    break;
                }
                break;
            case 2:
                e99 e99Var = (e99) obj;
                ProfileActivity profileActivity = e99Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                byte b2 = 0;
                e99Var.a(false);
                e99Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        e99Var.c();
                        break;
                    } else {
                        an.i3(new d99(e99Var, b2), 500L);
                        break;
                    }
                }
                break;
            default:
                ((poe) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                izb izbVar = (izb) obj;
                izbVar.a = false;
                izbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((sk6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((poe) obj).f();
                break;
        }
    }
}
