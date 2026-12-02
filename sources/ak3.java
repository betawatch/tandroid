// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ak3 extends UndoView {
    public final /* synthetic */ yk3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak3(yk3 yk3Var, Activity activity) {
        super(activity);
        this.k0 = yk3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            xk3[] xk3VarArr = this.k0.f0;
            if (i >= xk3VarArr.length) {
                return true;
            }
            if (xk3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            yk3 yk3Var = this.k0;
            yk3Var.U4(true, true);
            if (yk3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= yk3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) yk3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var.T1.remove(i2);
                    yk3Var.f0[0].d.f();
                    gl.d3(new li7(this, i2, dialog, (byte) 18));
                } else {
                    yk3Var.U4(false, true);
                }
            }
            yk3Var.I2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        yk3 yk3Var = this.k0;
        UndoView[] undoViewArr = yk3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                yk3Var.w1 = Math.max(0.0f, (gl.M(8.0f) + getMeasuredHeight()) - f);
                yk3Var.u5();
            }
        }
    }
}
