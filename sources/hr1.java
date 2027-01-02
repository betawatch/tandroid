// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hr1 extends e5f {
    public final /* synthetic */ ku1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr1(ku1 ku1Var, Context context, int i, ave aveVar) {
        super(i, aveVar, context);
        this.e = ku1Var;
    }

    @Override // e5f, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        ku1 ku1Var = this.e;
        aVar = ((e) ku1Var).actionBar;
        if (aVar.D() || ku1Var.m8()) {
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
