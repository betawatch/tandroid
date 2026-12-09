// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dh1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dh1(Object obj, View view, Object obj2, byte b) {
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
                hh1 hh1Var = ((eh1) obj2).n;
                int measuredHeight = hh1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((ig9) obj).a;
                if (!(view2 instanceof vd2)) {
                    if (view2 instanceof pm1) {
                        aVar = ((e) hh1Var).actionBar;
                        if (aVar != null && hh1Var.Y != null) {
                            float y = view.getY();
                            aVar2 = ((e) hh1Var).actionBar;
                            ((pm1) view).i0((y + aVar2.getMeasuredHeight()) - hh1Var.Y.getBackgroundTranslationY(), hh1Var.Y.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (hh1Var.Y.getHeightWithKeyboard() - bm.M(48.0f)) - hh1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) hh1Var).actionBar;
                    ((vd2) view).B3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - hh1Var.Y.getBackgroundTranslationY(), hh1Var.Y.getMeasuredWidth(), hh1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final f32 f32Var = (f32) obj2;
                f32Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                t22 t22Var = (t22) view;
                if (f32Var.I1 == t22Var) {
                    ds0 ds0Var = (ds0) obj;
                    z52 z52Var = f32Var.i2;
                    AnimatorSet animatorSet = f32Var.p2;
                    if (animatorSet != null) {
                        f32Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = t22Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = z52Var.f;
                    } else if (op9.f(13.0f, f32Var.q0(), currentItemTop) <= t22Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = z52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    fya fyaVar = new fya(new fo4(0.0f));
                    fyaVar.b(new cv3() { // from class: r12
                        @Override // cv3
                        public final void a(fya fyaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            f32 f32Var2 = f32.this;
                            l22 l22Var = f32Var2.j1;
                            t22 t22Var2 = f32Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            l22Var.getClass();
                            l22Var.a(t22Var2, valueOf);
                            f32Var2.i2.b(bm.U1(f, f2, f5));
                            f32Var2.q1(f32Var2.H1, 0);
                            f32Var2.q1(f32Var2.I1, 0);
                        }
                    });
                    fyaVar.a(new g31(f32Var, ds0Var, b2));
                    gya gyaVar = new gya(500.0f);
                    fyaVar.m = gyaVar;
                    gyaVar.a(1.0f);
                    fyaVar.m.b(1000.0f);
                    fyaVar.h();
                    f32Var.z2 = fyaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
