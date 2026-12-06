// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tuc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vuc b;

    public /* synthetic */ tuc(vuc vucVar, byte b) {
        this.a = b;
        this.b = vucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vuc vucVar = this.b;
        switch (b) {
            case 0:
                vucVar.getClass();
                vucVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                vucVar.U.c();
                break;
            case 1:
                vucVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vucVar.invalidate();
                vucVar.U.c();
                break;
            case 2:
                vucVar.getClass();
                vucVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                vucVar.U.c();
                break;
            case 3:
                vucVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                break;
            case 4:
                vucVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                break;
            default:
                vucVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                break;
        }
    }
}
