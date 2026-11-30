// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d53 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                whb whbVar = (whb) obj;
                whbVar.a = true;
                whbVar.notifyDataSetChanged();
                break;
            case 1:
                v86 v86Var = (v86) obj;
                if (v86Var.P.isShowing()) {
                    v86Var.g();
                    break;
                }
                break;
            case 2:
                eu8 eu8Var = (eu8) obj;
                ProfileActivity profileActivity = eu8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                eu8Var.a(false);
                eu8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        eu8Var.c();
                        break;
                    } else {
                        gl.e3(new om8(eu8Var, (byte) 11), 500L);
                        break;
                    }
                }
                break;
            default:
                ((wkc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                whb whbVar = (whb) obj;
                whbVar.a = false;
                whbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((v86) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((wkc) obj).f();
                break;
        }
    }
}
