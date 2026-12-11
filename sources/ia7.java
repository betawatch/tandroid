// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ia7 extends crc {
    public final /* synthetic */ eb7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia7(eb7 eb7Var, Context context, ab7 ab7Var) {
        super(context, ab7Var);
        this.W = eb7Var;
    }

    @Override // crc, android.view.View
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
                ya7 ya7Var = (ya7) view;
                if (ya7Var.a == 0) {
                    z = ya7Var.e.i;
                    break;
                }
            }
            i++;
        }
        if (z) {
            return false;
        }
        return z(motionEvent);
    }

    @Override // crc
    public final void s() {
        View view = this.e[0];
        if (view instanceof ya7) {
            ((ya7) view).e.U();
        }
    }

    @Override // crc
    public final void u(boolean z) {
        eb7 eb7Var = this.W;
        eb7Var.e.setSelectedTab(eb7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof ya7) {
            ((ya7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof ya7) {
            ((ya7) view2).e.F();
        }
    }
}
