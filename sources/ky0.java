// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ky0 extends a {
    public final /* synthetic */ rqa H1;
    public final /* synthetic */ oy0 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky0(oy0 oy0Var, Context context, rqa rqaVar) {
        super(context, null);
        this.I1 = oy0Var;
        this.H1 = rqaVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        oy0 oy0Var = this.I1;
        if (oy0Var.F1 && oy0Var.G1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.H1.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.I1.W0();
    }
}
