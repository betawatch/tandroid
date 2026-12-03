// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class es1 extends a4c {
    public final /* synthetic */ cw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es1(cw1 cw1Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.e = cw1Var;
    }

    @Override // a4c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        cw1 cw1Var = this.e;
        aVar = ((e) cw1Var).actionBar;
        if (aVar.B() || cw1Var.b8()) {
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
