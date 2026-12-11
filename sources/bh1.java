// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                View view2 = ((zf9) obj).a;
                if (!(view2 instanceof td2)) {
                    if (view2 instanceof mm1) {
                        aVar = ((e) fh1Var).actionBar;
                        if (aVar != null && fh1Var.Y != null) {
                            float y = view.getY();
                            aVar2 = ((e) fh1Var).actionBar;
                            ((mm1) view).i0((y + aVar2.getMeasuredHeight()) - fh1Var.Y.getBackgroundTranslationY(), fh1Var.Y.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (fh1Var.Y.getHeightWithKeyboard() - am.M(48.0f)) - fh1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) fh1Var).actionBar;
                    ((td2) view).F3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - fh1Var.Y.getBackgroundTranslationY(), fh1Var.Y.getMeasuredWidth(), fh1Var.Y.getBackgroundSizeY(), 0, 0, 0);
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
                    } else if (gp9.f(13.0f, b32Var.q0(), currentItemTop) <= p22Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = v52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    zxa zxaVar = new zxa(new eo4(0.0f));
                    zxaVar.b(new av3() { // from class: n12
                        @Override // av3
                        public final void a(zxa zxaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            b32 b32Var2 = b32.this;
                            h22 h22Var = b32Var2.j1;
                            p22 p22Var2 = b32Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            h22Var.getClass();
                            h22Var.a(p22Var2, valueOf);
                            b32Var2.i2.b(am.U1(f, f2, f5));
                            b32Var2.q1(b32Var2.H1, 0);
                            b32Var2.q1(b32Var2.I1, 0);
                        }
                    });
                    zxaVar.a(new g31(b32Var, es0Var, b2));
                    aya ayaVar = new aya(500.0f);
                    zxaVar.m = ayaVar;
                    ayaVar.a(1.0f);
                    zxaVar.m.b(1000.0f);
                    zxaVar.h();
                    b32Var.z2 = zxaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
