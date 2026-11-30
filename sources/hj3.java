// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hj3 extends UndoView {
    public final /* synthetic */ gk3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj3(gk3 gk3Var, Activity activity) {
        super(activity);
        this.k0 = gk3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            fk3[] fk3VarArr = this.k0.f0;
            if (i >= fk3VarArr.length) {
                return true;
            }
            if (fk3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            gk3 gk3Var = this.k0;
            gk3Var.T4(true, true);
            if (gk3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= gk3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) gk3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var.T1.remove(i2);
                    gk3Var.f0[0].d.f();
                    hl.d3(new lh7(this, i2, dialog, (byte) 18));
                } else {
                    gk3Var.T4(false, true);
                }
            }
            gk3Var.H2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        gk3 gk3Var = this.k0;
        UndoView[] undoViewArr = gk3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                gk3Var.w1 = Math.max(0.0f, (hl.M(8.0f) + getMeasuredHeight()) - f);
                gk3Var.t5();
            }
        }
    }
}
