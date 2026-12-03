// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tg1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tg1(Object obj, View view, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = view;
        this.c = obj2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        View view = this.b;
        Object obj2 = this.d;
        byte b2 = 1;
        switch (b) {
            case 0:
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                xg1 xg1Var = ((ug1) obj2).n;
                int measuredHeight = xg1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((od9) obj).a;
                if (!(view2 instanceof ld2)) {
                    if (view2 instanceof em1) {
                        aVar = ((e) xg1Var).actionBar;
                        if (aVar != null && xg1Var.Y != null) {
                            float y = view.getY();
                            aVar2 = ((e) xg1Var).actionBar;
                            ((em1) view).k0((y + aVar2.getMeasuredHeight()) - xg1Var.Y.getBackgroundTranslationY(), xg1Var.Y.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (xg1Var.Y.getHeightWithKeyboard() - ol.M(48.0f)) - xg1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) xg1Var).actionBar;
                    ((ld2) view).E3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - xg1Var.Y.getBackgroundTranslationY(), xg1Var.Y.getMeasuredWidth(), xg1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final w22 w22Var = (w22) obj2;
                w22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                k22 k22Var = (k22) view;
                if (w22Var.I1 == k22Var) {
                    sr0 sr0Var = (sr0) obj;
                    q52 q52Var = w22Var.i2;
                    AnimatorSet animatorSet = w22Var.p2;
                    if (animatorSet != null) {
                        w22Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = k22Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = q52Var.f;
                    } else if (cn9.f(13.0f, w22Var.q0(), currentItemTop) <= k22Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = q52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    mva mvaVar = new mva(new on4(0.0f));
                    mvaVar.b(new su3() { // from class: i12
                        @Override // su3
                        public final void a(mva mvaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            w22 w22Var2 = w22.this;
                            c22 c22Var = w22Var2.j1;
                            k22 k22Var2 = w22Var2.H1;
                            c22Var.getClass();
                            c22Var.b(k22Var2, f5);
                            w22Var2.i2.b(ol.S1(f, f2, f5));
                            w22Var2.q1(w22Var2.H1, 0);
                            w22Var2.q1(w22Var2.I1, 0);
                        }
                    });
                    mvaVar.a(new v21(w22Var, sr0Var, b2));
                    nva nvaVar = new nva(500.0f);
                    mvaVar.m = nvaVar;
                    nvaVar.a(1.0f);
                    mvaVar.m.b(1000.0f);
                    mvaVar.h();
                    w22Var.z2 = mvaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
