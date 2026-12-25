// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gp3 extends UndoView {
    public final /* synthetic */ eq3 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp3(eq3 eq3Var, Activity activity) {
        super(activity);
        this.n0 = eq3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            dq3[] dq3VarArr = this.n0.i0;
            if (i >= dq3VarArr.length) {
                return true;
            }
            if (dq3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            eq3 eq3Var = this.n0;
            eq3Var.c5(true, true);
            if (eq3Var.W1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= eq3Var.W1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) eq3Var.W1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) eq3Var.W1.remove(i2);
                    eq3Var.i0[0].d.f();
                    cn.g3(new gs7(this, i2, dialog, (byte) 18));
                } else {
                    eq3Var.c5(false, true);
                }
            }
            eq3Var.P2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        eq3 eq3Var = this.n0;
        UndoView[] undoViewArr = eq3Var.C0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                eq3Var.z1 = Math.max(0.0f, (cn.M(8.0f) + getMeasuredHeight()) - f);
                eq3Var.C5();
            }
        }
    }
}
