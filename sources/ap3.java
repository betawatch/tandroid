// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ap3 extends UndoView {
    public final /* synthetic */ yp3 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap3(yp3 yp3Var, Activity activity) {
        super(activity);
        this.n0 = yp3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            xp3[] xp3VarArr = this.n0.i0;
            if (i >= xp3VarArr.length) {
                return true;
            }
            if (xp3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            yp3 yp3Var = this.n0;
            yp3Var.c5(true, true);
            if (yp3Var.W1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= yp3Var.W1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) yp3Var.W1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) yp3Var.W1.remove(i2);
                    yp3Var.i0[0].d.f();
                    an.h3(new bs7(this, i2, dialog, (byte) 18));
                } else {
                    yp3Var.c5(false, true);
                }
            }
            yp3Var.P2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        yp3 yp3Var = this.n0;
        UndoView[] undoViewArr = yp3Var.C0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                yp3Var.z1 = Math.max(0.0f, (an.M(8.0f) + getMeasuredHeight()) - f);
                yp3Var.C5();
            }
        }
    }
}
