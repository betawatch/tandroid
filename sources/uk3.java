// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class uk3 extends UndoView {
    public final /* synthetic */ sl3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk3(sl3 sl3Var, Activity activity) {
        super(activity);
        this.k0 = sl3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            rl3[] rl3VarArr = this.k0.f0;
            if (i >= rl3VarArr.length) {
                return true;
            }
            if (rl3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            sl3 sl3Var = this.k0;
            sl3Var.U4(true, true);
            if (sl3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= sl3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) sl3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) sl3Var.T1.remove(i2);
                    sl3Var.f0[0].d.f();
                    pl.e3(new fj7(this, i2, dialog, (byte) 18));
                } else {
                    sl3Var.U4(false, true);
                }
            }
            sl3Var.I2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        sl3 sl3Var = this.k0;
        UndoView[] undoViewArr = sl3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                sl3Var.w1 = Math.max(0.0f, (pl.M(8.0f) + getMeasuredHeight()) - f);
                sl3Var.u5();
            }
        }
    }
}
