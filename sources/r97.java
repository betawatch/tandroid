// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r97 extends tqc {
    public final /* synthetic */ ma7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r97(ma7 ma7Var, Context context, ia7 ia7Var) {
        super(context, ia7Var);
        this.W = ma7Var;
    }

    @Override // tqc, android.view.View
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
                ga7 ga7Var = (ga7) view;
                if (ga7Var.a == 0) {
                    z = ga7Var.e.i;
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

    @Override // tqc
    public final void t() {
        View view = this.e[0];
        if (view instanceof ga7) {
            ((ga7) view).e.U();
        }
    }

    @Override // tqc
    public final void w(boolean z) {
        ma7 ma7Var = this.W;
        ma7Var.e.setSelectedTab(ma7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof ga7) {
            ((ga7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof ga7) {
            ((ga7) view2).e.F();
        }
    }
}
