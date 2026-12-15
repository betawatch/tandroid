// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class eh1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eh1(Object obj, View view, Object obj2, byte b) {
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
                ih1 ih1Var = ((fh1) obj2).n;
                int measuredHeight = ih1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((eh9) obj).a;
                if (!(view2 instanceof yd2)) {
                    if (view2 instanceof lm1) {
                        aVar = ((e) ih1Var).actionBar;
                        if (aVar != null && ih1Var.Y != null) {
                            float y = view.getY();
                            aVar2 = ((e) ih1Var).actionBar;
                            ((lm1) view).g0((y + aVar2.getMeasuredHeight()) - ih1Var.Y.getBackgroundTranslationY(), ih1Var.Y.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (ih1Var.Y.getHeightWithKeyboard() - bm.M(48.0f)) - ih1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) ih1Var).actionBar;
                    ((yd2) view).I3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - ih1Var.Y.getBackgroundTranslationY(), ih1Var.Y.getMeasuredWidth(), ih1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final b32 b32Var = (b32) obj2;
                b32Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                p22 p22Var = (p22) view;
                if (b32Var.I1 == p22Var) {
                    es0 es0Var = (es0) obj;
                    v52 v52Var = b32Var.i2;
                    AnimatorSet animatorSet = b32Var.p2;
                    if (animatorSet != null) {
                        b32Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = p22Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = v52Var.f;
                    } else if (ps9.f(13.0f, b32Var.q0(), currentItemTop) <= p22Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = v52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    mza mzaVar = new mza(new uo4(0.0f));
                    mzaVar.b(new qv3() { // from class: n12
                        @Override // qv3
                        public final void a(mza mzaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            b32 b32Var2 = b32.this;
                            h22 h22Var = b32Var2.j1;
                            p22 p22Var2 = b32Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            h22Var.getClass();
                            h22Var.a(p22Var2, valueOf);
                            b32Var2.i2.b(bm.U1(f, f2, f5));
                            b32Var2.q1(b32Var2.H1, 0);
                            b32Var2.q1(b32Var2.I1, 0);
                        }
                    });
                    mzaVar.a(new g31(b32Var, es0Var, b2));
                    nza nzaVar = new nza(500.0f);
                    mzaVar.m = nzaVar;
                    nzaVar.a(1.0f);
                    mzaVar.m.b(1000.0f);
                    mzaVar.h();
                    b32Var.z2 = mzaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
