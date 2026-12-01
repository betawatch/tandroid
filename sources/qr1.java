// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qr1 extends f3c {
    public final /* synthetic */ ov1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr1(ov1 ov1Var, Context context, int i, ysb ysbVar) {
        super(i, ysbVar, context);
        this.e = ov1Var;
    }

    @Override // f3c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        ov1 ov1Var = this.e;
        aVar = ((e) ov1Var).actionBar;
        if (aVar.C() || ov1Var.a8()) {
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
