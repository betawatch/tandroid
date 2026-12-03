// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class iz0 extends a {
    public final /* synthetic */ psa I1;
    public final /* synthetic */ mz0 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz0(mz0 mz0Var, Context context, psa psaVar) {
        super(context, null);
        this.J1 = mz0Var;
        this.I1 = psaVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        mz0 mz0Var = this.J1;
        if (mz0Var.B1 && mz0Var.C1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.J1.Q0();
    }
}
