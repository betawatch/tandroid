// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bu1 extends ajc {
    public final /* synthetic */ yx1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu1(yx1 yx1Var, Context context, int i, h8c h8cVar) {
        super(i, h8cVar, context);
        this.e = yx1Var;
    }

    @Override // ajc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        yx1 yx1Var = this.e;
        aVar = ((e) yx1Var).actionBar;
        if (aVar.D() || yx1Var.i8()) {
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
