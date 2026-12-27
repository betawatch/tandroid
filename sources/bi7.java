// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bi7 extends fpe {
    public final /* synthetic */ xi7 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi7(xi7 xi7Var, Context context, ti7 ti7Var) {
        super(context, ti7Var);
        this.c0 = xi7Var;
    }

    @Override // fpe, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i = 0;
        while (true) {
            View[] viewArr = this.c0.f.e;
            if (i >= viewArr.length) {
                z = false;
                break;
            }
            View view = viewArr[i];
            if (view != null) {
                ri7 ri7Var = (ri7) view;
                if (ri7Var.a == 0) {
                    z = ri7Var.e.i;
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

    @Override // fpe
    public final void t() {
        View view = this.e[0];
        if (view instanceof ri7) {
            ((ri7) view).e.U();
        }
    }

    @Override // fpe
    public final void v(boolean z) {
        xi7 xi7Var = this.c0;
        xi7Var.e.setSelectedTab(xi7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof ri7) {
            ((ri7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof ri7) {
            ((ri7) view2).e.F();
        }
    }
}
