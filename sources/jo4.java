// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jo4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ qo4 e;

    public /* synthetic */ jo4(qo4 qo4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = qo4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        qo4 qo4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = of4.A(f2, f3, f, f3);
                qo4Var.getClass();
                qo4Var.i.setX(A + (qo4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                qo4Var.l.setAlpha(f4);
                qo4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = of4.A(f2, f3, f, f3);
                qo4Var.getClass();
                qo4Var.i.setX(A2 + (qo4Var.f.getWidth() - i));
                qo4Var.l.setAlpha(f);
                qo4Var.j.setAlpha(f);
                break;
        }
    }
}
