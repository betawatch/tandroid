// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class b97 extends woc {
    public final /* synthetic */ w97 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b97(w97 w97Var, Context context, s97 s97Var) {
        super(context, s97Var);
        this.W = w97Var;
    }

    @Override // woc, android.view.View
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
                q97 q97Var = (q97) view;
                if (q97Var.a == 0) {
                    z = q97Var.e.i;
                    break;
                }
            }
            i++;
        }
        if (z) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // woc
    public final void t() {
        View view = this.e[0];
        if (view instanceof q97) {
            ((q97) view).e.U();
        }
    }

    @Override // woc
    public final void v(boolean z) {
        w97 w97Var = this.W;
        w97Var.e.setSelectedTab(w97Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof q97) {
            ((q97) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof q97) {
            ((q97) view2).e.F();
        }
    }
}
