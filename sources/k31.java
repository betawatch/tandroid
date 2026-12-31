// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k31 extends c99 {
    public final /* synthetic */ byte q1 = 0;
    public final /* synthetic */ Object r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k31(zw2 zw2Var, Context context, int i, wue wueVar) {
        super(4, i, wueVar, context, null);
        this.r1 = zw2Var;
    }

    @Override // c99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        c41 c41Var;
        switch (this.q1) {
            case 0:
                n31 n31Var = (n31) this.r1;
                if (motionEvent.getAction() == 0) {
                    c41 c41Var2 = n31Var.n;
                    if (c41Var2 != null) {
                        c41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (c41Var = n31Var.n) != null) {
                    c41Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // c99
    public final void g() {
        switch (this.q1) {
            case 1:
                super.g();
                zw2 zw2Var = (zw2) this.r1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = zw2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) zw2Var.w.getSystemService("window")).updateViewLayout(zw2Var.y, zw2Var.x);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // c99
    public final void j() {
        switch (this.q1) {
            case 0:
                c41 c41Var = c41.x;
                if (c41Var != null) {
                    c41Var.i(false);
                }
                ((n31) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k31(n31 n31Var, e eVar, Context context, int i, wue wueVar) {
        super(3, i, wueVar, context, eVar);
        this.r1 = n31Var;
    }
}
