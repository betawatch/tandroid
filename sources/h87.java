// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h87 extends xnc {
    public final /* synthetic */ c97 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h87(c97 c97Var, Context context, y87 y87Var) {
        super(context, y87Var);
        this.W = c97Var;
    }

    @Override // xnc, android.view.View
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
                w87 w87Var = (w87) view;
                if (w87Var.a == 0) {
                    z = w87Var.e.i;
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

    @Override // xnc
    public final void t() {
        View view = this.e[0];
        if (view instanceof w87) {
            ((w87) view).e.U();
        }
    }

    @Override // xnc
    public final void v(boolean z) {
        c97 c97Var = this.W;
        c97Var.e.setSelectedTab(c97Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof w87) {
            ((w87) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof w87) {
            ((w87) view2).e.F();
        }
    }
}
