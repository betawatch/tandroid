// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hb7 extends ftc {
    public final /* synthetic */ dc7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb7(dc7 dc7Var, Context context, zb7 zb7Var) {
        super(context, zb7Var);
        this.W = dc7Var;
    }

    @Override // ftc, android.view.View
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
                xb7 xb7Var = (xb7) view;
                if (xb7Var.a == 0) {
                    z = xb7Var.e.i;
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

    @Override // ftc
    public final void t() {
        View view = this.e[0];
        if (view instanceof xb7) {
            ((xb7) view).e.U();
        }
    }

    @Override // ftc
    public final void w(boolean z) {
        dc7 dc7Var = this.W;
        dc7Var.e.setSelectedTab(dc7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof xb7) {
            ((xb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof xb7) {
            ((xb7) view2).e.F();
        }
    }
}
