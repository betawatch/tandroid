// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class js1 extends gwe {
    public final /* synthetic */ yv1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js1(yv1 yv1Var, Context context, int i, ule uleVar) {
        super(i, uleVar, context);
        this.e = yv1Var;
    }

    @Override // gwe, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        yv1 yv1Var = this.e;
        aVar = ((e) yv1Var).actionBar;
        if (aVar.D() || yv1Var.m8()) {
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
