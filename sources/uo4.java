// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uo4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ bp4 e;

    public /* synthetic */ uo4(bp4 bp4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = bp4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        bp4 bp4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = ig4.A(f2, f3, f, f3);
                bp4Var.getClass();
                bp4Var.i.setX(A + (bp4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                bp4Var.l.setAlpha(f4);
                bp4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = ig4.A(f2, f3, f, f3);
                bp4Var.getClass();
                bp4Var.i.setX(A2 + (bp4Var.f.getWidth() - i));
                bp4Var.l.setAlpha(f);
                bp4Var.j.setAlpha(f);
                break;
        }
    }
}
