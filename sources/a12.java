// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a12 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a12(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        int i = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                s12 s12Var = (s12) obj2;
                s12Var.v2.setAlpha(0.0f);
                s12Var.v2.setTranslationY(hl.M(78.0f) + i);
                d12 d12Var = s12Var.Y1;
                k12 k12Var = s12Var.v2;
                d12Var.getClass();
                d12Var.b(k12Var, 1.0f);
                s12Var.U2.setAlpha(0.0f);
                pta ptaVar = new pta((Object) s12Var.w2, (wl4) pta.p, 0.0f);
                ptaVar.m.a(0.75f);
                ptaVar.m.b(500.0f);
                ptaVar.b(new h10(this, (byte) 3));
                ptaVar.a(new y11(this, (vq0) obj, (byte) 2));
                s12Var.q3 = ptaVar;
                ptaVar.h();
                break;
            default:
                kp kpVar = (kp) obj2;
                ((ra9) kpVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                kpVar.c = null;
                break;
        }
    }
}
