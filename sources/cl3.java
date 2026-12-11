// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cl3 extends UndoView {
    public final /* synthetic */ am3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl3(am3 am3Var, Activity activity) {
        super(activity);
        this.k0 = am3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            zl3[] zl3VarArr = this.k0.f0;
            if (i >= zl3VarArr.length) {
                return true;
            }
            if (zl3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            am3 am3Var = this.k0;
            am3Var.V4(true, true);
            if (am3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= am3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) am3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var.T1.remove(i2);
                    am3Var.f0[0].d.f();
                    am.f3(new pk7(this, i2, dialog, (byte) 18));
                } else {
                    am3Var.V4(false, true);
                }
            }
            am3Var.I2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        am3 am3Var = this.k0;
        UndoView[] undoViewArr = am3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                am3Var.w1 = Math.max(0.0f, (am.M(8.0f) + getMeasuredHeight()) - f);
                am3Var.v5();
            }
        }
    }
}
