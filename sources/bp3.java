// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bp3 extends UndoView {
    public final /* synthetic */ zp3 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp3(zp3 zp3Var, Activity activity) {
        super(activity);
        this.n0 = zp3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            yp3[] yp3VarArr = this.n0.i0;
            if (i >= yp3VarArr.length) {
                return true;
            }
            if (yp3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            zp3 zp3Var = this.n0;
            zp3Var.c5(true, true);
            if (zp3Var.W1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= zp3Var.W1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) zp3Var.W1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) zp3Var.W1.remove(i2);
                    zp3Var.i0[0].d.f();
                    an.h3(new ps7(this, i2, dialog, (byte) 18));
                } else {
                    zp3Var.c5(false, true);
                }
            }
            zp3Var.P2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        zp3 zp3Var = this.n0;
        UndoView[] undoViewArr = zp3Var.C0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                zp3Var.z1 = Math.max(0.0f, (an.M(8.0f) + getMeasuredHeight()) - f);
                zp3Var.C5();
            }
        }
    }
}
