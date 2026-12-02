// default package

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class gg1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gg1(Object obj, View view, Object obj2, byte b) {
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
                kg1 kg1Var = ((hg1) obj2).n;
                int measuredHeight = kg1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                int i = top < 0 ? -top : 0;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                View view2 = ((zc9) obj).a;
                if (!(view2 instanceof yc2)) {
                    if (view2 instanceof rl1) {
                        aVar = ((e) kg1Var).actionBar;
                        if (aVar != null && kg1Var.Y != null) {
                            float y = view.getY();
                            aVar2 = ((e) kg1Var).actionBar;
                            ((rl1) view).j0((y + aVar2.getMeasuredHeight()) - kg1Var.Y.getBackgroundTranslationY(), kg1Var.Y.getBackgroundSizeY());
                            break;
                        }
                    }
                } else {
                    int i2 = measuredHeight2 - i;
                    int heightWithKeyboard = (kg1Var.Y.getHeightWithKeyboard() - gl.M(48.0f)) - kg1Var.w.getTop();
                    float y2 = view.getY();
                    aVar3 = ((e) kg1Var).actionBar;
                    ((yc2) view).D3(i, i2, heightWithKeyboard, 0.0f, (y2 + aVar3.getMeasuredHeight()) - kg1Var.Y.getBackgroundTranslationY(), kg1Var.Y.getMeasuredWidth(), kg1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                    break;
                }
                break;
            default:
                final j22 j22Var = (j22) obj2;
                j22Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                x12 x12Var = (x12) view;
                if (j22Var.I1 == x12Var) {
                    gr0 gr0Var = (gr0) obj;
                    d52 d52Var = j22Var.i2;
                    AnimatorSet animatorSet = j22Var.p2;
                    if (animatorSet != null) {
                        j22Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = x12Var.getCurrentItemTop();
                    if (currentItemTop == Integer.MAX_VALUE) {
                        z = d52Var.f;
                    } else if (nm9.f(13.0f, j22Var.q0(), currentItemTop) <= x12Var.getButtonsHideOffset()) {
                        z = true;
                    }
                    final float f = d52Var.d;
                    final float f2 = z ? 1.0f : 0.0f;
                    uua uuaVar = new uua(new vm4(0.0f));
                    uuaVar.b(new yt3() { // from class: v02
                        @Override // yt3
                        public final void a(uua uuaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            j22 j22Var2 = j22.this;
                            p12 p12Var = j22Var2.j1;
                            x12 x12Var2 = j22Var2.H1;
                            Float valueOf = Float.valueOf(f5);
                            p12Var.getClass();
                            p12Var.a(x12Var2, valueOf);
                            j22Var2.i2.b(gl.S1(f, f2, f5));
                            j22Var2.q1(j22Var2.H1, 0);
                            j22Var2.q1(j22Var2.I1, 0);
                        }
                    });
                    uuaVar.a(new j21(j22Var, gr0Var, b2));
                    vua vuaVar = new vua(500.0f);
                    uuaVar.m = vuaVar;
                    vuaVar.a(1.0f);
                    uuaVar.m.b(1000.0f);
                    uuaVar.h();
                    j22Var.z2 = uuaVar;
                    break;
                }
                break;
        }
        return true;
    }
}
