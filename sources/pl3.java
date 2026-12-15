// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pl3 extends UndoView {
    public final /* synthetic */ nm3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl3(nm3 nm3Var, Activity activity) {
        super(activity);
        this.k0 = nm3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            mm3[] mm3VarArr = this.k0.f0;
            if (i >= mm3VarArr.length) {
                return true;
            }
            if (mm3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            nm3 nm3Var = this.k0;
            nm3Var.V4(true, true);
            if (nm3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= nm3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) nm3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) nm3Var.T1.remove(i2);
                    nm3Var.f0[0].d.f();
                    bm.f3(new ml7(this, i2, dialog, (byte) 18));
                } else {
                    nm3Var.V4(false, true);
                }
            }
            nm3Var.I2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        nm3 nm3Var = this.k0;
        UndoView[] undoViewArr = nm3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                nm3Var.w1 = Math.max(0.0f, (bm.M(8.0f) + getMeasuredHeight()) - f);
                nm3Var.v5();
            }
        }
    }
}
