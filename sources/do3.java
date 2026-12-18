// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class do3 extends UndoView {
    public final /* synthetic */ bp3 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do3(bp3 bp3Var, Activity activity) {
        super(activity);
        this.n0 = bp3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            ap3[] ap3VarArr = this.n0.i0;
            if (i >= ap3VarArr.length) {
                return true;
            }
            if (ap3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            bp3 bp3Var = this.n0;
            bp3Var.c5(true, true);
            if (bp3Var.W1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= bp3Var.W1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) bp3Var.W1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var.W1.remove(i2);
                    bp3Var.i0[0].d.f();
                    cm.f3(new ir7(this, i2, dialog, (byte) 18));
                } else {
                    bp3Var.c5(false, true);
                }
            }
            bp3Var.P2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        bp3 bp3Var = this.n0;
        UndoView[] undoViewArr = bp3Var.C0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                bp3Var.z1 = Math.max(0.0f, (cm.M(8.0f) + getMeasuredHeight()) - f);
                bp3Var.D5();
            }
        }
    }
}
