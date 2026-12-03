// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ug1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ug1(Object obj, View view, Object obj2, byte b) {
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
                yg1 yg1Var = ((vg1) obj2).n;
                int measuredHeight = yg1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((pd9) obj).a;
                if (!(view2 instanceof md2)) {
                    if (view2 instanceof fm1) {
                        aVar = ((e) yg1Var).actionBar;
                        if (aVar != null && yg1Var.Y != null) {
                            float y = view.getY();
                            aVar2 = ((e) yg1Var).actionBar;
                            ((fm1) view).k0((y + aVar2.getMeasuredHeight()) - yg1Var.Y.getBackgroundTranslationY(), yg1Var.Y.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (yg1Var.Y.getHeightWithKeyboard() - pl.M(48.0f)) - yg1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) yg1Var).actionBar;
                    ((md2) view).E3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - yg1Var.Y.getBackgroundTranslationY(), yg1Var.Y.getMeasuredWidth(), yg1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final x22 x22Var = (x22) obj2;
                x22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                l22 l22Var = (l22) view;
                if (x22Var.I1 == l22Var) {
                    tr0 tr0Var = (tr0) obj;
                    r52 r52Var = x22Var.i2;
                    AnimatorSet animatorSet = x22Var.p2;
                    if (animatorSet != null) {
                        x22Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = l22Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = r52Var.f;
                    } else if (ep9.f(13.0f, x22Var.q0(), currentItemTop) <= l22Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = r52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    nva nvaVar = new nva(new qn4(0.0f));
                    nvaVar.b(new tu3() { // from class: j12
                        @Override // tu3
                        public final void a(nva nvaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            x22 x22Var2 = x22.this;
                            d22 d22Var = x22Var2.j1;
                            l22 l22Var2 = x22Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            d22Var.getClass();
                            d22Var.a(l22Var2, valueOf);
                            x22Var2.i2.b(pl.T1(f, f2, f5));
                            x22Var2.q1(x22Var2.H1, 0);
                            x22Var2.q1(x22Var2.I1, 0);
                        }
                    });
                    nvaVar.a(new w21(x22Var, tr0Var, b2));
                    ova ovaVar = new ova(500.0f);
                    nvaVar.m = ovaVar;
                    ovaVar.a(1.0f);
                    nvaVar.m.b(1000.0f);
                    nvaVar.h();
                    x22Var.z2 = nvaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
