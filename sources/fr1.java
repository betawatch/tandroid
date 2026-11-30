// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fr1 extends z1c {
    public final /* synthetic */ cv1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(cv1 cv1Var, Context context, int i, trb trbVar) {
        super(i, trbVar, context);
        this.e = cv1Var;
    }

    @Override // z1c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        cv1 cv1Var = this.e;
        aVar = ((e) cv1Var).actionBar;
        if (aVar.y() || cv1Var.a8()) {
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
