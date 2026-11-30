// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                s12Var.v2.setTranslationY(gl.M(78.0f) + i);
                d12 d12Var = s12Var.Y1;
                k12 k12Var = s12Var.v2;
                Float valueOf = Float.valueOf(1.0f);
                d12Var.getClass();
                d12Var.a(k12Var, valueOf);
                s12Var.U2.setAlpha(0.0f);
                hsa hsaVar = new hsa((Object) s12Var.w2, (rl4) hsa.p, 0.0f);
                hsaVar.m.a(0.75f);
                hsaVar.m.b(500.0f);
                hsaVar.b(new h10(this, (byte) 3));
                hsaVar.a(new y11(this, (vq0) obj, (byte) 2));
                s12Var.q3 = hsaVar;
                hsaVar.h();
                break;
            default:
                kp kpVar = (kp) obj2;
                ((l99) kpVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                kpVar.c = null;
                break;
        }
    }
}
