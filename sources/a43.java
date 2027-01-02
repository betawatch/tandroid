// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a43 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                zcb zcbVar = (zcb) obj;
                zcbVar.a = true;
                zcbVar.notifyDataSetChanged();
                break;
            case 1:
                a96 a96Var = (a96) obj;
                if (a96Var.S.isShowing()) {
                    a96Var.e();
                    break;
                }
                break;
            case 2:
                st8 st8Var = (st8) obj;
                ProfileActivity profileActivity = st8Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                st8Var.a(false);
                st8Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.z()) {
                        st8Var.c();
                        break;
                    } else {
                        pm.i3(new xs8(st8Var, b2), 500L);
                        break;
                    }
                }
                break;
            default:
                ((drf) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zcb zcbVar = (zcb) obj;
                zcbVar.a = false;
                zcbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((a96) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((drf) obj).f();
                break;
        }
    }
}
