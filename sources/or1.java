// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class or1 extends c5f {
    public final /* synthetic */ wu1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or1(wu1 wu1Var, Context context, int i, wue wueVar) {
        super(i, wueVar, context);
        this.e = wu1Var;
    }

    @Override // c5f, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        wu1 wu1Var = this.e;
        aVar = ((e) wu1Var).actionBar;
        if (aVar.D() || wu1Var.m8()) {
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
