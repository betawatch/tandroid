// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ql3 extends UndoView {
    public final /* synthetic */ om3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql3(om3 om3Var, Activity activity) {
        super(activity);
        this.k0 = om3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            nm3[] nm3VarArr = this.k0.f0;
            if (i >= nm3VarArr.length) {
                return true;
            }
            if (nm3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            om3 om3Var = this.k0;
            om3Var.V4(true, true);
            if (om3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= om3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) om3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.T1.remove(i2);
                    om3Var.f0[0].d.f();
                    bm.f3(new ql7(this, i2, dialog, (byte) 18));
                } else {
                    om3Var.V4(false, true);
                }
            }
            om3Var.I2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        om3 om3Var = this.k0;
        UndoView[] undoViewArr = om3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                om3Var.w1 = Math.max(0.0f, (bm.M(8.0f) + getMeasuredHeight()) - f);
                om3Var.v5();
            }
        }
    }
}
