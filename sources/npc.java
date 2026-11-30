// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class npc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ppc b;

    public /* synthetic */ npc(ppc ppcVar, byte b) {
        this.a = b;
        this.b = ppcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ppc ppcVar = this.b;
        switch (b) {
            case 0:
                ppcVar.getClass();
                ppcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                ppcVar.U.c();
                break;
            case 1:
                ppcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ppcVar.invalidate();
                ppcVar.U.c();
                break;
            case 2:
                ppcVar.getClass();
                ppcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                ppcVar.U.c();
                break;
            case 3:
                ppcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                break;
            case 4:
                ppcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                break;
            default:
                ppcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                break;
        }
    }
}
