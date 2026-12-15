// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jb7 extends htc {
    public final /* synthetic */ fc7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb7(fc7 fc7Var, Context context, bc7 bc7Var) {
        super(context, bc7Var);
        this.W = fc7Var;
    }

    @Override // htc, android.view.View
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
                zb7 zb7Var = (zb7) view;
                if (zb7Var.a == 0) {
                    z = zb7Var.e.i;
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

    @Override // htc
    public final void t() {
        View view = this.e[0];
        if (view instanceof zb7) {
            ((zb7) view).e.U();
        }
    }

    @Override // htc
    public final void w(boolean z) {
        fc7 fc7Var = this.W;
        fc7Var.e.setSelectedTab(fc7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof zb7) {
            ((zb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof zb7) {
            ((zb7) view2).e.F();
        }
    }
}
