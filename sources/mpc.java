// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mpc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ npc b;

    public /* synthetic */ mpc(npc npcVar, byte b) {
        this.a = b;
        this.b = npcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        npc npcVar = this.b;
        switch (b) {
            case 0:
                npcVar.getClass();
                npcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                npcVar.a(npcVar.S, npcVar.T);
                break;
            default:
                npcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                npcVar.invalidate();
                break;
        }
    }
}
