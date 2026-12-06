// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class scb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ scb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ucb ucbVar = (ucb) obj2;
                r75[] r75VarArr = (r75[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < r75VarArr.length; i++) {
                    ucbVar.c[i] = (ucbVar.d[i] * floatValue) + ((1.0f - floatValue) * ucbVar.e[i]);
                }
                ucbVar.invalidate();
                break;
            case 1:
                bnb bnbVar = (bnb) obj2;
                bnbVar.getClass();
                ((anb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bnbVar.i();
                break;
            case 2:
                ((View) ((dad) ((sg9) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(ul.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-ul.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                vuc vucVar = (vuc) obj2;
                irc ircVar = (irc) obj;
                ircVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ircVar.c();
                int i2 = ircVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && vucVar.S) {
                    vucVar.R.pause();
                    AnimatorSet animatorSet = vucVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((yvc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((l87) obj).invalidate();
                break;
            default:
                fwc fwcVar = (fwc) obj2;
                fwcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (fwcVar.c - r0)) + fwcVar.e);
                fwcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (fwcVar.d - r0)) + fwcVar.f);
                ((suc) obj).invalidate();
                break;
        }
    }
}
