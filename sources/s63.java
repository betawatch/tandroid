// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s63 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                spb spbVar = (spb) obj;
                spbVar.a = true;
                spbVar.notifyDataSetChanged();
                break;
            case 1:
                re6 re6Var = (re6) obj;
                if (re6Var.S.isShowing()) {
                    re6Var.g();
                    break;
                }
                break;
            case 2:
                b29 b29Var = (b29) obj;
                ProfileActivity profileActivity = b29Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                b29Var.a(false);
                b29Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.z()) {
                        b29Var.c();
                        break;
                    } else {
                        nm.i3(new gz8(b29Var, (byte) 5), 500L);
                        break;
                    }
                }
                break;
            default:
                ((ajf) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                spb spbVar = (spb) obj;
                spbVar.a = false;
                spbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((re6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((ajf) obj).f();
                break;
        }
    }
}
