// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d31 extends x69 {
    public final /* synthetic */ byte n1 = 0;
    public final /* synthetic */ Object o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d31(xx2 xx2Var, Context context, int i, wqb wqbVar) {
        super(4, i, wqbVar, context, null);
        this.o1 = xx2Var;
    }

    @Override // x69, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        v31 v31Var;
        switch (this.n1) {
            case 0:
                g31 g31Var = (g31) this.o1;
                if (motionEvent.getAction() == 0) {
                    v31 v31Var2 = g31Var.n;
                    if (v31Var2 != null) {
                        v31Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (v31Var = g31Var.n) != null) {
                    v31Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // x69
    public final void g() {
        switch (this.n1) {
            case 1:
                super.g();
                xx2 xx2Var = (xx2) this.o1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = xx2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) xx2Var.w.getSystemService("window")).updateViewLayout(xx2Var.y, xx2Var.x);
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // x69
    public final void j() {
        switch (this.n1) {
            case 0:
                v31 v31Var = v31.x;
                if (v31Var != null) {
                    v31Var.i(false);
                }
                ((g31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 24));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d31(g31 g31Var, e eVar, Context context, int i, wqb wqbVar) {
        super(3, i, wqbVar, context, eVar);
        this.o1 = g31Var;
    }
}
