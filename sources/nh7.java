// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nh7 extends qne {
    public final /* synthetic */ ji7 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh7(ji7 ji7Var, Context context, fi7 fi7Var) {
        super(context, fi7Var);
        this.c0 = ji7Var;
    }

    @Override // qne, android.view.View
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
                di7 di7Var = (di7) view;
                if (di7Var.a == 0) {
                    z = di7Var.e.i;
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

    @Override // qne
    public final void t() {
        View view = this.e[0];
        if (view instanceof di7) {
            ((di7) view).e.U();
        }
    }

    @Override // qne
    public final void v(boolean z) {
        ji7 ji7Var = this.c0;
        ji7Var.e.setSelectedTab(ji7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof di7) {
            ((di7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof di7) {
            ((di7) view2).e.F();
        }
    }
}
