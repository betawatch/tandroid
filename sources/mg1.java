// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mg1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mg1(Object obj, View view, Object obj2, byte b) {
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
                pg1 pg1Var = ((ng1) obj2).n;
                int measuredHeight = pg1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((z89) obj).a;
                if (!(view2 instanceof nb2)) {
                    if (view2 instanceof pl1) {
                        aVar = ((e) pg1Var).actionBar;
                        if (aVar != null && pg1Var.b0 != null) {
                            float y = view.getY();
                            aVar2 = ((e) pg1Var).actionBar;
                            ((pl1) view).e0((y + aVar2.getMeasuredHeight()) - pg1Var.b0.getBackgroundTranslationY(), pg1Var.b0.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (pg1Var.b0.getHeightWithKeyboard() - pm.M(48.0f)) - pg1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) pg1Var).actionBar;
                    ((nb2) view).X3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - pg1Var.b0.getBackgroundTranslationY(), pg1Var.b0.getMeasuredWidth(), pg1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final f12 f12Var = (f12) obj2;
                f12Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                t02 t02Var = (t02) view;
                if (f12Var.L1 == t02Var) {
                    fs0 fs0Var = (fs0) obj;
                    x32 x32Var = f12Var.l2;
                    AnimatorSet animatorSet = f12Var.s2;
                    if (animatorSet != null) {
                        f12Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = t02Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = x32Var.f;
                    } else if (s98.e(13.0f, f12Var.q0(), currentItemTop) <= t02Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = x32Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    eoa eoaVar = new eoa(new jl4(0.0f));
                    eoaVar.b(new gt3() { // from class: uz1
                        @Override // gt3
                        public final void a(eoa eoaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            f12 f12Var2 = f12.this;
                            n02 n02Var = f12Var2.m1;
                            t02 t02Var2 = f12Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            n02Var.getClass();
                            n02Var.a(t02Var2, valueOf);
                            f12Var2.l2.b(pm.V1(f, f2, f5));
                            f12Var2.q1(f12Var2.K1, 0);
                            f12Var2.q1(f12Var2.L1, 0);
                        }
                    });
                    eoaVar.a(new a31(f12Var, fs0Var, b2));
                    foa foaVar = new foa(500.0f);
                    eoaVar.m = foaVar;
                    foaVar.a(1.0f);
                    eoaVar.m.b(1000.0f);
                    eoaVar.h();
                    f12Var.C2 = eoaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
