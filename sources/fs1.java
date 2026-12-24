// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fs1 extends cbc {
    public final /* synthetic */ zv1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs1(zv1 zv1Var, Context context, int i, k0c k0cVar) {
        super(i, k0cVar, context);
        this.e = zv1Var;
    }

    @Override // cbc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        zv1 zv1Var = this.e;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.C() || zv1Var.a8()) {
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
