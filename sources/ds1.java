// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ds1 extends o5c {
    public final /* synthetic */ bw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds1(bw1 bw1Var, Context context, int i, hvb hvbVar) {
        super(i, hvbVar, context);
        this.e = bw1Var;
    }

    @Override // o5c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        bw1 bw1Var = this.e;
        aVar = ((e) bw1Var).actionBar;
        if (aVar.C() || bw1Var.b8()) {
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
