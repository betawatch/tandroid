// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class li7 extends z5d {
    public final /* synthetic */ gj7 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li7(gj7 gj7Var, Context context, cj7 cj7Var) {
        super(context, cj7Var);
        this.c0 = gj7Var;
    }

    @Override // z5d, android.view.View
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
                aj7 aj7Var = (aj7) view;
                if (aj7Var.a == 0) {
                    z = aj7Var.e.i;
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

    @Override // z5d
    public final void u() {
        View view = this.e[0];
        if (view instanceof aj7) {
            ((aj7) view).e.U();
        }
    }

    @Override // z5d
    public final void w(boolean z) {
        gj7 gj7Var = this.c0;
        gj7Var.e.setSelectedTab(gj7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof aj7) {
            ((aj7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof aj7) {
            ((aj7) view2).e.F();
        }
    }
}
