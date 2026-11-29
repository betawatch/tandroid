// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ds1 extends c1c {
    public final /* synthetic */ zv1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds1(zv1 zv1Var, Context context, int i, wqb wqbVar) {
        super(i, wqbVar, context);
        this.e = zv1Var;
    }

    @Override // c1c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        zv1 zv1Var = this.e;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.z() || zv1Var.c8()) {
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
