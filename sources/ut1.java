// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ut1 extends e2e {
    public final /* synthetic */ rx1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut1(rx1 rx1Var, Context context, int i, krd krdVar) {
        super(i, krdVar, context);
        this.e = rx1Var;
    }

    @Override // e2e, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        rx1 rx1Var = this.e;
        aVar = ((e) rx1Var).actionBar;
        if (aVar.D() || rx1Var.m8()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
