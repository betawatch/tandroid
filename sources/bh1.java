// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bh1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bh1(Object obj, View view, Object obj2, byte b) {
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
                fh1 fh1Var = ((ch1) obj2).n;
                int measuredHeight = fh1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((cj9) obj).a;
                if (!(view2 instanceof yd2)) {
                    if (view2 instanceof im1) {
                        aVar = ((e) fh1Var).actionBar;
                        if (aVar != null && fh1Var.Y != null) {
                            float y = view.getY();
                            aVar2 = ((e) fh1Var).actionBar;
                            ((im1) view).g0((y + aVar2.getMeasuredHeight()) - fh1Var.Y.getBackgroundTranslationY(), fh1Var.Y.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (fh1Var.Y.getHeightWithKeyboard() - bm.M(48.0f)) - fh1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) fh1Var).actionBar;
                    ((yd2) view).S3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - fh1Var.Y.getBackgroundTranslationY(), fh1Var.Y.getMeasuredWidth(), fh1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final u22 u22Var = (u22) obj2;
                u22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                i22 i22Var = (i22) view;
                if (u22Var.I1 == i22Var) {
                    cs0 cs0Var = (cs0) obj;
                    p52 p52Var = u22Var.i2;
                    AnimatorSet animatorSet = u22Var.p2;
                    if (animatorSet != null) {
                        u22Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = i22Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = p52Var.f;
                    } else if (nu9.f(13.0f, u22Var.q0(), currentItemTop) <= i22Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = p52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    l1b l1bVar = new l1b(new to4(0.0f));
                    l1bVar.b(new sv3() { // from class: g12
                        @Override // sv3
                        public final void a(l1b l1bVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            u22 u22Var2 = u22.this;
                            a22 a22Var = u22Var2.j1;
                            i22 i22Var2 = u22Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            a22Var.getClass();
                            a22Var.a(i22Var2, valueOf);
                            u22Var2.i2.b(bm.V1(f, f2, f5));
                            u22Var2.q1(u22Var2.H1, 0);
                            u22Var2.q1(u22Var2.I1, 0);
                        }
                    });
                    l1bVar.a(new d31(u22Var, cs0Var, b2));
                    m1b m1bVar = new m1b(500.0f);
                    l1bVar.m = m1bVar;
                    m1bVar.a(1.0f);
                    l1bVar.m.b(1000.0f);
                    l1bVar.h();
                    u22Var.z2 = l1bVar;
                    break;
                }
                break;
        }
        return true;
    }
}
