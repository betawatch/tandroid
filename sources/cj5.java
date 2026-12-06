// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ dj5 c;

    public /* synthetic */ cj5(dj5 dj5Var, boolean z, byte b) {
        this.a = b;
        this.c = dj5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        nw1 nw1Var;
        xu xuVar;
        byte b = this.a;
        boolean z = this.b;
        dj5 dj5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                dj5Var.x = f;
                dj5Var.e.setTranslationY(f * ul.M(48.0f));
                dj5Var.e.setPadding(0, 0, 0, (int) (dj5Var.x * ul.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                dj5Var.F = f;
                dj5Var.n.setScaleX(ul.T1(0.95f, 1.0f, f));
                dj5Var.n.setScaleY(ul.T1(0.95f, 1.0f, dj5Var.F));
                ps1 ps1Var = dj5Var.f;
                if (ps1Var != null && (nw1Var = ps1Var.a) != null && (xuVar = nw1Var.a4) != null) {
                    xuVar.setScaleX(ul.T1(1.0f, 0.95f, dj5Var.F));
                    dj5Var.f.a.a4.setScaleY(ul.T1(1.0f, 0.95f, dj5Var.F));
                }
                dj5Var.h.setAlpha(dj5Var.F);
                if (!z) {
                    dj5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
