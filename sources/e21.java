// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e21 extends q69 {
    public final /* synthetic */ byte n1 = 1;
    public final /* synthetic */ Object o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e21(ax2 ax2Var, Context context, int i, kqb kqbVar) {
        super(4, i, kqbVar, context, null);
        this.o1 = ax2Var;
    }

    @Override // q69, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        w21 w21Var;
        switch (this.n1) {
            case 0:
                h21 h21Var = (h21) this.o1;
                if (motionEvent.getAction() == 0) {
                    w21 w21Var2 = h21Var.n;
                    if (w21Var2 != null) {
                        w21Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (w21Var = h21Var.n) != null) {
                    w21Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // q69
    public final void g() {
        switch (this.n1) {
            case 1:
                super.g();
                ax2 ax2Var = (ax2) this.o1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = ax2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) ax2Var.w.getSystemService("window")).updateViewLayout(ax2Var.y, ax2Var.x);
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // q69
    public final void j() {
        switch (this.n1) {
            case 0:
                w21 w21Var = w21.x;
                if (w21Var != null) {
                    w21Var.i(false);
                }
                ((h21) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 23));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e21(h21 h21Var, e eVar, Context context, int i, kqb kqbVar) {
        super(3, i, kqbVar, context, eVar);
        this.o1 = h21Var;
    }
}
