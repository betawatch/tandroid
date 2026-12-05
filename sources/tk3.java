// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tk3 extends UndoView {
    public final /* synthetic */ rl3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk3(rl3 rl3Var, Activity activity) {
        super(activity);
        this.k0 = rl3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            ql3[] ql3VarArr = this.k0.f0;
            if (i >= ql3VarArr.length) {
                return true;
            }
            if (ql3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            rl3 rl3Var = this.k0;
            rl3Var.U4(true, true);
            if (rl3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= rl3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) rl3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var.T1.remove(i2);
                    rl3Var.f0[0].d.f();
                    pl.e3(new qj7(this, i2, dialog, (byte) 18));
                } else {
                    rl3Var.U4(false, true);
                }
            }
            rl3Var.I2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        rl3 rl3Var = this.k0;
        UndoView[] undoViewArr = rl3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                rl3Var.w1 = Math.max(0.0f, (pl.M(8.0f) + getMeasuredHeight()) - f);
                rl3Var.u5();
            }
        }
    }
}
