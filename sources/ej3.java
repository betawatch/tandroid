// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ej3 extends UndoView {
    public final /* synthetic */ dk3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej3(dk3 dk3Var, Activity activity) {
        super(activity);
        this.k0 = dk3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            ck3[] ck3VarArr = this.k0.f0;
            if (i >= ck3VarArr.length) {
                return true;
            }
            if (ck3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            dk3 dk3Var = this.k0;
            dk3Var.T4(true, true);
            if (dk3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= dk3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) dk3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) dk3Var.T1.remove(i2);
                    dk3Var.f0[0].d.f();
                    gl.d3(new ig7(this, i2, dialog, (byte) 18));
                } else {
                    dk3Var.T4(false, true);
                }
            }
            dk3Var.H2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        dk3 dk3Var = this.k0;
        UndoView[] undoViewArr = dk3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                dk3Var.w1 = Math.max(0.0f, (gl.M(8.0f) + getMeasuredHeight()) - f);
                dk3Var.t5();
            }
        }
    }
}
