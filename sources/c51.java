// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c51 extends bl9 {
    public final /* synthetic */ byte q1 = 0;
    public final /* synthetic */ Object r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c51(n13 n13Var, Context context, int i, z6c z6cVar) {
        super(4, i, z6cVar, context, null);
        this.r1 = n13Var;
    }

    @Override // bl9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        u51 u51Var;
        switch (this.q1) {
            case 0:
                f51 f51Var = (f51) this.r1;
                if (motionEvent.getAction() == 0) {
                    u51 u51Var2 = f51Var.n;
                    if (u51Var2 != null) {
                        u51Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (u51Var = f51Var.n) != null) {
                    u51Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // bl9
    public final void g() {
        switch (this.q1) {
            case 1:
                super.g();
                n13 n13Var = (n13) this.r1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = n13Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) n13Var.w.getSystemService("window")).updateViewLayout(n13Var.y, n13Var.x);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // bl9
    public final void j() {
        switch (this.q1) {
            case 0:
                u51 u51Var = u51.x;
                if (u51Var != null) {
                    u51Var.i(false);
                }
                ((f51) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c51(f51 f51Var, e eVar, Context context, int i, z6c z6cVar) {
        super(3, i, z6cVar, context, eVar);
        this.r1 = f51Var;
    }
}
