// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ip3 extends UndoView {
    public final /* synthetic */ gq3 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip3(gq3 gq3Var, Activity activity) {
        super(activity);
        this.n0 = gq3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            fq3[] fq3VarArr = this.n0.i0;
            if (i >= fq3VarArr.length) {
                return true;
            }
            if (fq3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            gq3 gq3Var = this.n0;
            gq3Var.c5(true, true);
            if (gq3Var.W1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= gq3Var.W1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) gq3Var.W1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var.W1.remove(i2);
                    gq3Var.i0[0].d.f();
                    cn.g3(new us7(this, i2, dialog, (byte) 18));
                } else {
                    gq3Var.c5(false, true);
                }
            }
            gq3Var.P2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        gq3 gq3Var = this.n0;
        UndoView[] undoViewArr = gq3Var.C0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                gq3Var.z1 = Math.max(0.0f, (cn.M(8.0f) + getMeasuredHeight()) - f);
                gq3Var.C5();
            }
        }
    }
}
