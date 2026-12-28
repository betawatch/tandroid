// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gh1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gh1(Object obj, View view, Object obj2, byte b) {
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
                jh1 jh1Var = ((hh1) obj2).n;
                int measuredHeight = jh1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((kg9) obj).a;
                if (!(view2 instanceof od2)) {
                    if (view2 instanceof om1) {
                        aVar = ((e) jh1Var).actionBar;
                        if (aVar != null && jh1Var.b0 != null) {
                            float y = view.getY();
                            aVar2 = ((e) jh1Var).actionBar;
                            ((om1) view).h0((y + aVar2.getMeasuredHeight()) - jh1Var.b0.getBackgroundTranslationY(), jh1Var.b0.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (jh1Var.b0.getHeightWithKeyboard() - nm.M(48.0f)) - jh1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) jh1Var).actionBar;
                    ((od2) view).U3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - jh1Var.b0.getBackgroundTranslationY(), jh1Var.b0.getMeasuredWidth(), jh1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final v22 v22Var = (v22) obj2;
                v22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                j22 j22Var = (j22) view;
                if (v22Var.L1 == j22Var) {
                    rs0 rs0Var = (rs0) obj;
                    n52 n52Var = v22Var.l2;
                    AnimatorSet animatorSet = v22Var.s2;
                    if (animatorSet != null) {
                        v22Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = j22Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = n52Var.f;
                    } else if (g59.f(13.0f, v22Var.q0(), currentItemTop) <= j22Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = n52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    xxa xxaVar = new xxa(new op4(0.0f));
                    xxaVar.b(new fw3() { // from class: k12
                        @Override // fw3
                        public final void a(xxa xxaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            v22 v22Var2 = v22.this;
                            d22 d22Var = v22Var2.m1;
                            j22 j22Var2 = v22Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            d22Var.getClass();
                            d22Var.a(j22Var2, valueOf);
                            v22Var2.l2.b(nm.V1(f, f2, f5));
                            v22Var2.q1(v22Var2.K1, 0);
                            v22Var2.q1(v22Var2.L1, 0);
                        }
                    });
                    xxaVar.a(new q31(v22Var, rs0Var, b2));
                    yxa yxaVar = new yxa(500.0f);
                    xxaVar.m = yxaVar;
                    yxaVar.a(1.0f);
                    xxaVar.m.b(1000.0f);
                    xxaVar.h();
                    v22Var.C2 = xxaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
