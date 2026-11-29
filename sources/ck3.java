// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ck3 extends UndoView {
    public final /* synthetic */ bl3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(bl3 bl3Var, Activity activity) {
        super(activity);
        this.k0 = bl3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            al3[] al3VarArr = this.k0.f0;
            if (i >= al3VarArr.length) {
                return true;
            }
            if (al3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            bl3 bl3Var = this.k0;
            bl3Var.U4(true, true);
            if (bl3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= bl3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) bl3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var.T1.remove(i2);
                    bl3Var.f0[0].d.f();
                    hm.c3(new eh7(this, i2, dialog, (byte) 18));
                } else {
                    bl3Var.U4(false, true);
                }
            }
            bl3Var.I2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        bl3 bl3Var = this.k0;
        UndoView[] undoViewArr = bl3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                bl3Var.w1 = Math.max(0.0f, (hm.L(8.0f) + getMeasuredHeight()) - f);
                bl3Var.u5();
            }
        }
    }
}
