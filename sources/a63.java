// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                jkb jkbVar = (jkb) obj;
                jkbVar.a = true;
                jkbVar.notifyDataSetChanged();
                break;
            case 1:
                wa6 wa6Var = (wa6) obj;
                if (wa6Var.P.isShowing()) {
                    wa6Var.h();
                    break;
                }
                break;
            case 2:
                rw8 rw8Var = (rw8) obj;
                ProfileActivity profileActivity = rw8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                rw8Var.a(false);
                rw8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        rw8Var.c();
                        break;
                    } else {
                        gl.e3(new bj8(rw8Var, (byte) 15), 500L);
                        break;
                    }
                }
                break;
            default:
                ((lnc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jkb jkbVar = (jkb) obj;
                jkbVar.a = false;
                jkbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((wa6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((lnc) obj).f();
                break;
        }
    }
}
