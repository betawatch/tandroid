// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class et1 extends ugc {
    public final /* synthetic */ zw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et1(zw1 zw1Var, Context context, int i, f6c f6cVar) {
        super(i, f6cVar, context);
        this.e = zw1Var;
    }

    @Override // ugc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        zw1 zw1Var = this.e;
        aVar = ((e) zw1Var).actionBar;
        if (aVar.B() || zw1Var.f8()) {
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
