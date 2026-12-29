// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hh1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hh1(Object obj, View view, Object obj2, byte b) {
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
                kh1 kh1Var = ((ih1) obj2).n;
                int measuredHeight = kh1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((ci9) obj).a;
                if (!(view2 instanceof pd2)) {
                    if (view2 instanceof pm1) {
                        aVar = ((e) kh1Var).actionBar;
                        if (aVar != null && kh1Var.b0 != null) {
                            float y = view.getY();
                            aVar2 = ((e) kh1Var).actionBar;
                            ((pm1) view).h0((y + aVar2.getMeasuredHeight()) - kh1Var.b0.getBackgroundTranslationY(), kh1Var.b0.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (kh1Var.b0.getHeightWithKeyboard() - nm.M(48.0f)) - kh1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) kh1Var).actionBar;
                    ((pd2) view).X3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - kh1Var.b0.getBackgroundTranslationY(), kh1Var.b0.getMeasuredWidth(), kh1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final w22 w22Var = (w22) obj2;
                w22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                k22 k22Var = (k22) view;
                if (w22Var.L1 == k22Var) {
                    rs0 rs0Var = (rs0) obj;
                    o52 o52Var = w22Var.l2;
                    AnimatorSet animatorSet = w22Var.s2;
                    if (animatorSet != null) {
                        w22Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = k22Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = o52Var.f;
                    } else if (y69.f(13.0f, w22Var.q0(), currentItemTop) <= k22Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = o52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    sza szaVar = new sza(new pp4(0.0f));
                    szaVar.b(new gw3() { // from class: l12
                        @Override // gw3
                        public final void a(sza szaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            w22 w22Var2 = w22.this;
                            e22 e22Var = w22Var2.m1;
                            k22 k22Var2 = w22Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            e22Var.getClass();
                            e22Var.a(k22Var2, valueOf);
                            w22Var2.l2.b(nm.V1(f, f2, f5));
                            w22Var2.q1(w22Var2.K1, 0);
                            w22Var2.q1(w22Var2.L1, 0);
                        }
                    });
                    szaVar.a(new r31(w22Var, rs0Var, b2));
                    tza tzaVar = new tza(500.0f);
                    szaVar.m = tzaVar;
                    tzaVar.a(1.0f);
                    szaVar.m.b(1000.0f);
                    szaVar.h();
                    w22Var.C2 = szaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
