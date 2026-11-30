// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g77 extends umc {
    public final /* synthetic */ b87 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g77(b87 b87Var, Context context, x77 x77Var) {
        super(context, x77Var);
        this.W = b87Var;
    }

    @Override // umc, android.view.View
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
                v77 v77Var = (v77) view;
                if (v77Var.a == 0) {
                    z = v77Var.e.i;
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

    @Override // umc
    public final void v() {
        View view = this.e[0];
        if (view instanceof v77) {
            ((v77) view).e.U();
        }
    }

    @Override // umc
    public final void x(boolean z) {
        b87 b87Var = this.W;
        b87Var.e.setSelectedTab(b87Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof v77) {
            ((v77) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof v77) {
            ((v77) view2).e.F();
        }
    }
}
