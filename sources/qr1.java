// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qr1 extends h3c {
    public final /* synthetic */ ov1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr1(ov1 ov1Var, Context context, int i, atb atbVar) {
        super(i, atbVar, context);
        this.e = ov1Var;
    }

    @Override // h3c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        ov1 ov1Var = this.e;
        aVar = ((e) ov1Var).actionBar;
        if (aVar.C() || ov1Var.b8()) {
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
