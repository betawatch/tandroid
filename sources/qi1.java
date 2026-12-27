// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qi1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qi1(Object obj, View view, Object obj2, byte b) {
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
                ui1 ui1Var = ((ri1) obj2).n;
                int measuredHeight = ui1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((pp9) obj).a;
                if (!(view2 instanceof wf2)) {
                    if (view2 instanceof zn1) {
                        aVar = ((e) ui1Var).actionBar;
                        if (aVar != null && ui1Var.b0 != null) {
                            float y = view.getY();
                            aVar2 = ((e) ui1Var).actionBar;
                            ((zn1) view).g0((y + aVar2.getMeasuredHeight()) - ui1Var.b0.getBackgroundTranslationY(), ui1Var.b0.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (ui1Var.b0.getHeightWithKeyboard() - an.M(48.0f)) - ui1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) ui1Var).actionBar;
                    ((wf2) view).U3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - ui1Var.b0.getBackgroundTranslationY(), ui1Var.b0.getMeasuredWidth(), ui1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final t42 t42Var = (t42) obj2;
                t42Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                h42 h42Var = (h42) view;
                if (t42Var.L1 == h42Var) {
                    pt0 pt0Var = (pt0) obj;
                    n72 n72Var = t42Var.l2;
                    AnimatorSet animatorSet = t42Var.s2;
                    if (animatorSet != null) {
                        t42Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = h42Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = n72Var.f;
                    } else if (de9.f(13.0f, t42Var.q0(), currentItemTop) <= h42Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = n72Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    z8b z8bVar = new z8b(new mt4(0.0f));
                    z8bVar.b(new gz3() { // from class: f32
                        @Override // gz3
                        public final void a(z8b z8bVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            t42 t42Var2 = t42.this;
                            z32 z32Var = t42Var2.m1;
                            h42 h42Var2 = t42Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            z32Var.getClass();
                            z32Var.a(h42Var2, valueOf);
                            t42Var2.l2.b(an.V1(f, f2, f5));
                            t42Var2.q1(t42Var2.K1, 0);
                            t42Var2.q1(t42Var2.L1, 0);
                        }
                    });
                    z8bVar.a(new s41(t42Var, pt0Var, b2));
                    a9b a9bVar = new a9b(500.0f);
                    z8bVar.m = a9bVar;
                    a9bVar.a(1.0f);
                    z8bVar.m.b(1000.0f);
                    z8bVar.h();
                    t42Var.C2 = z8bVar;
                    break;
                }
                break;
        }
        return true;
    }
}
