// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a63 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ikb ikbVar = (ikb) obj;
                ikbVar.a = true;
                ikbVar.notifyDataSetChanged();
                break;
            case 1:
                wa6 wa6Var = (wa6) obj;
                if (wa6Var.P.isShowing()) {
                    wa6Var.h();
                    break;
                }
                break;
            case 2:
                qw8 qw8Var = (qw8) obj;
                ProfileActivity profileActivity = qw8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                qw8Var.a(false);
                qw8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        qw8Var.c();
                        break;
                    } else {
                        gl.e3(new dl8(qw8Var, (byte) 13), 500L);
                        break;
                    }
                }
                break;
            default:
                ((hnc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ikb ikbVar = (ikb) obj;
                ikbVar.a = false;
                ikbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((wa6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((hnc) obj).f();
                break;
        }
    }
}
