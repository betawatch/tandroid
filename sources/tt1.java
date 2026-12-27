// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tt1 extends r0e {
    public final /* synthetic */ qx1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(qx1 qx1Var, Context context, int i, bqd bqdVar) {
        super(i, bqdVar, context);
        this.e = qx1Var;
    }

    @Override // r0e, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        qx1 qx1Var = this.e;
        aVar = ((e) qx1Var).actionBar;
        if (aVar.D() || qx1Var.m8()) {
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
