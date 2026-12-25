// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ui1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ui1(Object obj, View view, Object obj2, byte b) {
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
                yi1 yi1Var = ((vi1) obj2).n;
                int measuredHeight = yi1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((vo9) obj).a;
                if (!(view2 instanceof dg2)) {
                    if (view2 instanceof do1) {
                        aVar = ((e) yi1Var).actionBar;
                        if (aVar != null && yi1Var.b0 != null) {
                            float y = view.getY();
                            aVar2 = ((e) yi1Var).actionBar;
                            ((do1) view).f0((y + aVar2.getMeasuredHeight()) - yi1Var.b0.getBackgroundTranslationY(), yi1Var.b0.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (yi1Var.b0.getHeightWithKeyboard() - cn.M(48.0f)) - yi1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) yi1Var).actionBar;
                    ((dg2) view).T3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - yi1Var.b0.getBackgroundTranslationY(), yi1Var.b0.getMeasuredWidth(), yi1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final y42 y42Var = (y42) obj2;
                y42Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                m42 m42Var = (m42) view;
                if (y42Var.L1 == m42Var) {
                    tt0 tt0Var = (tt0) obj;
                    s72 s72Var = y42Var.l2;
                    AnimatorSet animatorSet = y42Var.s2;
                    if (animatorSet != null) {
                        y42Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = m42Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = s72Var.f;
                    } else if (hd9.f(13.0f, y42Var.p0(), currentItemTop) <= m42Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = s72Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    h8b h8bVar = new h8b(new rt4(0.0f));
                    h8bVar.b(new kz3() { // from class: k32
                        @Override // kz3
                        public final void a(h8b h8bVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            y42 y42Var2 = y42.this;
                            e42 e42Var = y42Var2.m1;
                            m42 m42Var2 = y42Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            e42Var.getClass();
                            e42Var.a(m42Var2, valueOf);
                            y42Var2.l2.b(cn.V1(f, f2, f5));
                            y42Var2.q1(y42Var2.K1, 0);
                            y42Var2.q1(y42Var2.L1, 0);
                        }
                    });
                    h8bVar.a(new w41(y42Var, tt0Var, b2));
                    i8b i8bVar = new i8b(500.0f);
                    h8bVar.m = i8bVar;
                    i8bVar.a(1.0f);
                    h8bVar.m.b(1000.0f);
                    h8bVar.h();
                    y42Var.C2 = h8bVar;
                    break;
                }
                break;
        }
        return true;
    }
}
