// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.b;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m6 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ActionBarLayout d;

    public m6(ActionBarLayout actionBarLayout, boolean z, boolean z2, boolean z3) {
        this.d = actionBarLayout;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActionBarLayout actionBarLayout = this.d;
        if (actionBarLayout.N0 != this) {
            return;
        }
        actionBarLayout.N0 = null;
        boolean z = this.a;
        if (z) {
            actionBarLayout.F0 = System.currentTimeMillis();
        }
        long nanoTime = System.nanoTime() / 1000000;
        long j = nanoTime - actionBarLayout.P0;
        if (j > 40 && z) {
            j = 0;
        } else if (j > 18) {
            j = 18;
        }
        actionBarLayout.P0 = nanoTime;
        boolean z2 = this.c;
        boolean z3 = this.b;
        float f = (j / ((z3 && z2) ? 190.0f : 150.0f)) + actionBarLayout.O0;
        actionBarLayout.O0 = f;
        if (f > 1.0f) {
            actionBarLayout.O0 = 1.0f;
            f = 1.0f;
        }
        e eVar = actionBarLayout.L;
        if (eVar != null) {
            eVar.onTransitionAnimationProgress(true, f);
        }
        e eVar2 = actionBarLayout.M;
        if (eVar2 != null) {
            eVar2.onTransitionAnimationProgress(false, actionBarLayout.O0);
        }
        e eVar3 = actionBarLayout.M;
        Integer valueOf = eVar3 != null ? Integer.valueOf(eVar3.getNavigationBarColor()) : null;
        e eVar4 = actionBarLayout.L;
        Integer valueOf2 = eVar4 != null ? Integer.valueOf(eVar4.getNavigationBarColor()) : null;
        e eVar5 = actionBarLayout.M;
        if (eVar5 != null && eVar5.isSupportEdgeToEdge() && valueOf2 != null) {
            valueOf = valueOf2;
        }
        e eVar6 = actionBarLayout.L;
        if (eVar6 != null && eVar6.isSupportEdgeToEdge() && valueOf != null) {
            valueOf2 = valueOf;
        }
        if (actionBarLayout.L != null && valueOf != null && valueOf2 != null) {
            int f2 = or2.f(qhf.a(actionBarLayout.O0 * 4.0f, 0.0f, 1.0f), valueOf.intValue(), valueOf2.intValue());
            l6 l6Var = actionBarLayout.K;
            if (l6Var != null && l6Var.sheetsStack != null) {
                for (int i = 0; i < actionBarLayout.K.sheetsStack.size(); i++) {
                    vi0 vi0Var = actionBarLayout.K.sheetsStack.get(i);
                    if (vi0Var.x()) {
                        f2 = vi0Var.e(f2);
                    }
                }
            }
            actionBarLayout.L.setNavigationBarColor(f2);
        }
        float interpolation = z3 ? z2 ? actionBarLayout.Q.getInterpolation(actionBarLayout.O0) : m93.h.getInterpolation(actionBarLayout.O0) : actionBarLayout.P.getInterpolation(actionBarLayout.O0);
        if (z2) {
            float a = qhf.a(interpolation, 0.0f, 1.0f);
            actionBarLayout.s.setAlpha(a);
            b bVar = actionBarLayout.s;
            if (z3) {
                float f3 = (0.3f * interpolation) + 0.7f;
                bVar.setScaleX(f3);
                actionBarLayout.s.setScaleY(f3);
                if (actionBarLayout.N != null) {
                    float f4 = 1.0f - interpolation;
                    actionBarLayout.s.setTranslationY(cn.M(40.0f) * f4);
                    actionBarLayout.N.setTranslationY((-cn.M(70.0f)) * f4);
                    float f5 = (interpolation * 0.05f) + 0.95f;
                    actionBarLayout.N.setScaleX(f5);
                    actionBarLayout.N.setScaleY(f5);
                }
                actionBarLayout.r.setAlpha((int) (46.0f * a));
                l8c.p0.setAlpha((int) (a * 255.0f));
                actionBarLayout.s.invalidate();
                actionBarLayout.invalidate();
            } else {
                bVar.setTranslationX((1.0f - interpolation) * cn.M(48.0f));
            }
        } else {
            float f6 = 1.0f - interpolation;
            float a2 = qhf.a(f6, 0.0f, 1.0f);
            actionBarLayout.w.setAlpha(a2);
            b bVar2 = actionBarLayout.w;
            if (z3) {
                float f7 = (f6 * 0.1f) + 0.9f;
                bVar2.setScaleX(f7);
                actionBarLayout.w.setScaleY(f7);
                actionBarLayout.r.setAlpha((int) (46.0f * a2));
                if (actionBarLayout.N == null) {
                    l8c.p0.setAlpha((int) (a2 * 255.0f));
                }
                actionBarLayout.s.invalidate();
                actionBarLayout.invalidate();
            } else {
                bVar2.setTranslationX(cn.M(48.0f) * interpolation);
            }
        }
        if (actionBarLayout.O0 < 1.0f) {
            actionBarLayout.g0(z2, false, z3);
        } else {
            actionBarLayout.E(false);
        }
    }
}
