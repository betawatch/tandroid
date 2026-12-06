// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iuc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ juc b;

    public /* synthetic */ iuc(juc jucVar, byte b) {
        this.a = b;
        this.b = jucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        juc jucVar = this.b;
        switch (b) {
            case 0:
                jucVar.getClass();
                jucVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jucVar.a(jucVar.S, jucVar.T);
                break;
            default:
                jucVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jucVar.invalidate();
                break;
        }
    }
}
