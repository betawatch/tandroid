// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx b;

    public /* synthetic */ tx(wx wxVar, byte b) {
        this.a = b;
        this.b = wxVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wx wxVar = this.b;
        switch (b) {
            case 0:
                wxVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wxVar.c.invalidate();
                wxVar.u();
                wxVar.r();
                break;
            case 1:
                wxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wxVar.A();
                wxVar.u();
                wxVar.r();
                break;
            default:
                wxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!wxVar.n) {
                    wxVar.A();
                }
                wxVar.u();
                wxVar.r();
                break;
        }
    }
}
