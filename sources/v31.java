// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v31 extends vc9 {
    public final /* synthetic */ byte q1 = 1;
    public final /* synthetic */ Object r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v31(my2 my2Var, Context context, int i, wie wieVar) {
        super(4, i, wieVar, context, null);
        this.r1 = my2Var;
    }

    @Override // vc9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        n41 n41Var;
        switch (this.q1) {
            case 0:
                y31 y31Var = (y31) this.r1;
                if (motionEvent.getAction() == 0) {
                    n41 n41Var2 = y31Var.n;
                    if (n41Var2 != null) {
                        n41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (n41Var = y31Var.n) != null) {
                    n41Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // vc9
    public final void g() {
        switch (this.q1) {
            case 1:
                super.g();
                my2 my2Var = (my2) this.r1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = my2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) my2Var.w.getSystemService("window")).updateViewLayout(my2Var.y, my2Var.x);
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // vc9
    public final void j() {
        switch (this.q1) {
            case 0:
                n41 n41Var = n41.x;
                if (n41Var != null) {
                    n41Var.i(false);
                }
                ((y31) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v31(y31 y31Var, e eVar, Context context, int i, wie wieVar) {
        super(3, i, wieVar, context, eVar);
        this.r1 = y31Var;
    }
}
