// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lc7 extends owc {
    public final /* synthetic */ hd7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc7(hd7 hd7Var, Context context, dd7 dd7Var) {
        super(context, dd7Var);
        this.W = hd7Var;
    }

    @Override // owc, android.view.View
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
                bd7 bd7Var = (bd7) view;
                if (bd7Var.a == 0) {
                    z = bd7Var.e.i;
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

    @Override // owc
    public final void u() {
        View view = this.e[0];
        if (view instanceof bd7) {
            ((bd7) view).e.U();
        }
    }

    @Override // owc
    public final void w(boolean z) {
        hd7 hd7Var = this.W;
        hd7Var.e.setSelectedTab(hd7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof bd7) {
            ((bd7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof bd7) {
            ((bd7) view2).e.F();
        }
    }
}
