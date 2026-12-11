// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ms1 extends j6c {
    public final /* synthetic */ hw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(hw1 hw1Var, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context);
        this.e = hw1Var;
    }

    @Override // j6c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        hw1 hw1Var = this.e;
        aVar = ((e) hw1Var).actionBar;
        if (aVar.C() || hw1Var.c8()) {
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
