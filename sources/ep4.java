// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ep4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ lp4 e;

    public /* synthetic */ ep4(lp4 lp4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = lp4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        lp4 lp4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = tg4.A(f2, f3, f, f3);
                lp4Var.getClass();
                lp4Var.i.setX(A + (lp4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                lp4Var.l.setAlpha(f4);
                lp4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = tg4.A(f2, f3, f, f3);
                lp4Var.getClass();
                lp4Var.i.setX(A2 + (lp4Var.f.getWidth() - i));
                lp4Var.l.setAlpha(f);
                lp4Var.j.setAlpha(f);
                break;
        }
    }
}
