// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class js1 extends v5c {
    public final /* synthetic */ gw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js1(gw1 gw1Var, Context context, int i, nvb nvbVar) {
        super(i, nvbVar, context);
        this.e = gw1Var;
    }

    @Override // v5c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        gw1 gw1Var = this.e;
        aVar = ((e) gw1Var).actionBar;
        if (aVar.C() || gw1Var.b8()) {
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
