// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class a97 extends woc {
    public final /* synthetic */ v97 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a97(v97 v97Var, Context context, r97 r97Var) {
        super(context, r97Var);
        this.W = v97Var;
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
                p97 p97Var = (p97) view;
                if (p97Var.a == 0) {
                    z = p97Var.e.i;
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
        if (view instanceof p97) {
            ((p97) view).e.U();
        }
    }

    @Override // woc
    public final void v(boolean z) {
        v97 v97Var = this.W;
        v97Var.e.setSelectedTab(v97Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof p97) {
            ((p97) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof p97) {
            ((p97) view2).e.F();
        }
    }
}
