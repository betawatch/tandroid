// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fr1 extends r0c {
    public final /* synthetic */ cv1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(cv1 cv1Var, Context context, int i, kqb kqbVar) {
        super(i, kqbVar, context);
        this.e = cv1Var;
    }

    @Override // r0c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        cv1 cv1Var = this.e;
        aVar = ((e) cv1Var).actionBar;
        if (aVar.z() || cv1Var.b8()) {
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
