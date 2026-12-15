// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class db7 extends vsc {
    public final /* synthetic */ yb7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db7(yb7 yb7Var, Context context, ub7 ub7Var) {
        super(context, ub7Var);
        this.W = yb7Var;
    }

    @Override // vsc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i = 0;
        while (true) {
            View[] viewArr = this.W.f.e;
            if (i >= viewArr.length) {
                z = false;
                break;
            }
            View view = viewArr[i];
            if (view != null) {
                sb7 sb7Var = (sb7) view;
                if (sb7Var.a == 0) {
                    z = sb7Var.e.i;
                    break;
                }
            }
            i++;
        }
        if (z) {
            return false;
        }
        return B(motionEvent);
    }

    @Override // vsc
    public final void t() {
        View view = this.e[0];
        if (view instanceof sb7) {
            ((sb7) view).e.U();
        }
    }

    @Override // vsc
    public final void w(boolean z) {
        yb7 yb7Var = this.W;
        yb7Var.e.setSelectedTab(yb7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof sb7) {
            ((sb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof sb7) {
            ((sb7) view2).e.F();
        }
    }
}
