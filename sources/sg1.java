// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sg1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sg1(Object obj, View view, Object obj2, byte b) {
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
                vg1 vg1Var = ((tg1) obj2).n;
                int measuredHeight = vg1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((rc9) obj).a;
                if (!(view2 instanceof hc2)) {
                    if (view2 instanceof wl1) {
                        aVar = ((e) vg1Var).actionBar;
                        if (aVar != null && vg1Var.b0 != null) {
                            float y = view.getY();
                            aVar2 = ((e) vg1Var).actionBar;
                            ((wl1) view).f0((y + aVar2.getMeasuredHeight()) - vg1Var.b0.getBackgroundTranslationY(), vg1Var.b0.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (vg1Var.b0.getHeightWithKeyboard() - pm.M(48.0f)) - vg1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) vg1Var).actionBar;
                    ((hc2) view).X3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - vg1Var.b0.getBackgroundTranslationY(), vg1Var.b0.getMeasuredWidth(), vg1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final s12 s12Var = (s12) obj2;
                s12Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                g12 g12Var = (g12) view;
                if (s12Var.L1 == g12Var) {
                    is0 is0Var = (is0) obj;
                    k42 k42Var = s12Var.l2;
                    AnimatorSet animatorSet = s12Var.s2;
                    if (animatorSet != null) {
                        s12Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = g12Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = k42Var.f;
                    } else if (dd8.e(13.0f, s12Var.p0(), currentItemTop) <= g12Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = k42Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    ata ataVar = new ata(new dn4(0.0f));
                    ataVar.b(new qu3() { // from class: h02
                        @Override // qu3
                        public final void a(ata ataVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            s12 s12Var2 = s12.this;
                            a12 a12Var = s12Var2.m1;
                            g12 g12Var2 = s12Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            a12Var.getClass();
                            a12Var.a(g12Var2, valueOf);
                            s12Var2.l2.b(pm.V1(f, f2, f5));
                            s12Var2.q1(s12Var2.K1, 0);
                            s12Var2.q1(s12Var2.L1, 0);
                        }
                    });
                    ataVar.a(new f31(s12Var, is0Var, b2));
                    bta btaVar = new bta(500.0f);
                    ataVar.m = btaVar;
                    btaVar.a(1.0f);
                    ataVar.m.b(1000.0f);
                    ataVar.h();
                    s12Var.C2 = ataVar;
                    break;
                }
                break;
        }
        return true;
    }
}
