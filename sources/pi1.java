// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pi1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pi1(Object obj, View view, Object obj2, byte b) {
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
                ti1 ti1Var = ((qi1) obj2).n;
                int measuredHeight = ti1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((qo9) obj).a;
                if (!(view2 instanceof vf2)) {
                    if (view2 instanceof yn1) {
                        aVar = ((e) ti1Var).actionBar;
                        if (aVar != null && ti1Var.b0 != null) {
                            float y = view.getY();
                            aVar2 = ((e) ti1Var).actionBar;
                            ((yn1) view).g0((y + aVar2.getMeasuredHeight()) - ti1Var.b0.getBackgroundTranslationY(), ti1Var.b0.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (ti1Var.b0.getHeightWithKeyboard() - an.M(48.0f)) - ti1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) ti1Var).actionBar;
                    ((vf2) view).U3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - ti1Var.b0.getBackgroundTranslationY(), ti1Var.b0.getMeasuredWidth(), ti1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final s42 s42Var = (s42) obj2;
                s42Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                g42 g42Var = (g42) view;
                if (s42Var.L1 == g42Var) {
                    pt0 pt0Var = (pt0) obj;
                    m72 m72Var = s42Var.l2;
                    AnimatorSet animatorSet = s42Var.s2;
                    if (animatorSet != null) {
                        s42Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = g42Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = m72Var.f;
                    } else if (dd9.f(13.0f, s42Var.q0(), currentItemTop) <= g42Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = m72Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    a8b a8bVar = new a8b(new lt4(0.0f));
                    a8bVar.b(new fz3() { // from class: e32
                        @Override // fz3
                        public final void a(a8b a8bVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            s42 s42Var2 = s42.this;
                            y32 y32Var = s42Var2.m1;
                            g42 g42Var2 = s42Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            y32Var.getClass();
                            y32Var.a(g42Var2, valueOf);
                            s42Var2.l2.b(an.V1(f, f2, f5));
                            s42Var2.q1(s42Var2.K1, 0);
                            s42Var2.q1(s42Var2.L1, 0);
                        }
                    });
                    a8bVar.a(new r41(s42Var, pt0Var, b2));
                    b8b b8bVar = new b8b(500.0f);
                    a8bVar.m = b8bVar;
                    b8bVar.a(1.0f);
                    a8bVar.m.b(1000.0f);
                    a8bVar.h();
                    s42Var.C2 = a8bVar;
                    break;
                }
                break;
        }
        return true;
    }
}
