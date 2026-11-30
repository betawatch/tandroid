// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e67 extends mlc {
    public final /* synthetic */ z67 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e67(z67 z67Var, Context context, v67 v67Var) {
        super(context, v67Var);
        this.W = z67Var;
    }

    @Override // mlc, android.view.View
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
                t67 t67Var = (t67) view;
                if (t67Var.a == 0) {
                    z = t67Var.e.i;
                    break;
                }
            }
            i++;
        }
        if (z) {
            return false;
        }
        return C(motionEvent);
    }

    @Override // mlc
    public final void v() {
        View view = this.e[0];
        if (view instanceof t67) {
            ((t67) view).e.U();
        }
    }

    @Override // mlc
    public final void x(boolean z) {
        z67 z67Var = this.W;
        z67Var.e.setSelectedTab(z67Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof t67) {
            ((t67) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof t67) {
            ((t67) view2).e.F();
        }
    }
}
