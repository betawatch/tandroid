// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dl3 extends UndoView {
    public final /* synthetic */ bm3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl3(bm3 bm3Var, Activity activity) {
        super(activity);
        this.k0 = bm3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            am3[] am3VarArr = this.k0.f0;
            if (i >= am3VarArr.length) {
                return true;
            }
            if (am3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            bm3 bm3Var = this.k0;
            bm3Var.U4(true, true);
            if (bm3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= bm3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) bm3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) bm3Var.T1.remove(i2);
                    bm3Var.f0[0].d.f();
                    bm.f3(new cl7(this, i2, dialog, (byte) 18));
                } else {
                    bm3Var.U4(false, true);
                }
            }
            bm3Var.H2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        bm3 bm3Var = this.k0;
        UndoView[] undoViewArr = bm3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                bm3Var.w1 = Math.max(0.0f, (bm.M(8.0f) + getMeasuredHeight()) - f);
                bm3Var.u5();
            }
        }
    }
}
