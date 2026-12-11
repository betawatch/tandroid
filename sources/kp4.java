// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ rp4 e;

    public /* synthetic */ kp4(rp4 rp4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = rp4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        rp4 rp4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = ah4.A(f2, f3, f, f3);
                rp4Var.getClass();
                rp4Var.i.setX(A + (rp4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                rp4Var.l.setAlpha(f4);
                rp4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = ah4.A(f2, f3, f, f3);
                rp4Var.getClass();
                rp4Var.i.setX(A2 + (rp4Var.f.getWidth() - i));
                rp4Var.l.setAlpha(f);
                rp4Var.j.setAlpha(f);
                break;
        }
    }
}
