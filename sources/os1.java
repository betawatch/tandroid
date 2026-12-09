// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class os1 extends p6c {
    public final /* synthetic */ kw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os1(kw1 kw1Var, Context context, int i, iwb iwbVar) {
        super(i, iwbVar, context);
        this.e = kw1Var;
    }

    @Override // p6c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        kw1 kw1Var = this.e;
        aVar = ((e) kw1Var).actionBar;
        if (aVar.C() || kw1Var.b8()) {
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
