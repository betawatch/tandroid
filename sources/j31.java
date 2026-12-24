// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class j31 extends hf9 {
    public final /* synthetic */ byte n1 = 1;
    public final /* synthetic */ Object o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j31(fz2 fz2Var, Context context, int i, k0c k0cVar) {
        super(4, i, k0cVar, context, null);
        this.o1 = fz2Var;
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b41 b41Var;
        switch (this.n1) {
            case 0:
                m31 m31Var = (m31) this.o1;
                if (motionEvent.getAction() == 0) {
                    b41 b41Var2 = m31Var.n;
                    if (b41Var2 != null) {
                        b41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (b41Var = m31Var.n) != null) {
                    b41Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // hf9
    public final void g() {
        switch (this.n1) {
            case 1:
                super.g();
                fz2 fz2Var = (fz2) this.o1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = fz2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) fz2Var.w.getSystemService("window")).updateViewLayout(fz2Var.y, fz2Var.x);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // hf9
    public final void j() {
        switch (this.n1) {
            case 0:
                b41 b41Var = b41.x;
                if (b41Var != null) {
                    b41Var.i(false);
                }
                ((m31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 24));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j31(m31 m31Var, e eVar, Context context, int i, k0c k0cVar) {
        super(3, i, k0cVar, context, eVar);
        this.o1 = m31Var;
    }
}
