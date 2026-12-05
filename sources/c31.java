// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c31 extends za9 {
    public final /* synthetic */ byte n1 = 0;
    public final /* synthetic */ Object o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c31(oy2 oy2Var, Context context, int i, hvb hvbVar) {
        super(4, i, hvbVar, context, null);
        this.o1 = oy2Var;
    }

    @Override // za9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        u31 u31Var;
        switch (this.n1) {
            case 0:
                f31 f31Var = (f31) this.o1;
                if (motionEvent.getAction() == 0) {
                    u31 u31Var2 = f31Var.n;
                    if (u31Var2 != null) {
                        u31Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (u31Var = f31Var.n) != null) {
                    u31Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // za9
    public final void g() {
        switch (this.n1) {
            case 1:
                super.g();
                oy2 oy2Var = (oy2) this.o1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = oy2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) oy2Var.w.getSystemService("window")).updateViewLayout(oy2Var.y, oy2Var.x);
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // za9
    public final void j() {
        switch (this.n1) {
            case 0:
                u31 u31Var = u31.x;
                if (u31Var != null) {
                    u31Var.i(false);
                }
                ((f31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 23));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c31(f31 f31Var, e eVar, Context context, int i, hvb hvbVar) {
        super(3, i, hvbVar, context, eVar);
        this.o1 = f31Var;
    }
}
