// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l97 extends mqc {
    public final /* synthetic */ ga7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l97(ga7 ga7Var, Context context, ca7 ca7Var) {
        super(context, ca7Var);
        this.W = ga7Var;
    }

    @Override // mqc, android.view.View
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
                aa7 aa7Var = (aa7) view;
                if (aa7Var.a == 0) {
                    z = aa7Var.e.i;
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

    @Override // mqc
    public final void t() {
        View view = this.e[0];
        if (view instanceof aa7) {
            ((aa7) view).e.U();
        }
    }

    @Override // mqc
    public final void v(boolean z) {
        ga7 ga7Var = this.W;
        ga7Var.e.setSelectedTab(ga7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof aa7) {
            ((aa7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof aa7) {
            ((aa7) view2).e.F();
        }
    }
}
