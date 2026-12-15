// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gb7 extends dtc {
    public final /* synthetic */ cc7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb7(cc7 cc7Var, Context context, yb7 yb7Var) {
        super(context, yb7Var);
        this.W = cc7Var;
    }

    @Override // dtc, android.view.View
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
                wb7 wb7Var = (wb7) view;
                if (wb7Var.a == 0) {
                    z = wb7Var.e.i;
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

    @Override // dtc
    public final void t() {
        View view = this.e[0];
        if (view instanceof wb7) {
            ((wb7) view).e.U();
        }
    }

    @Override // dtc
    public final void w(boolean z) {
        cc7 cc7Var = this.W;
        cc7Var.e.setSelectedTab(cc7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof wb7) {
            ((wb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof wb7) {
            ((wb7) view2).e.F();
        }
    }
}
