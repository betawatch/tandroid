// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fn4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ mn4 e;

    public /* synthetic */ fn4(mn4 mn4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = mn4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        mn4 mn4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = te4.A(f2, f3, f, f3);
                mn4Var.getClass();
                mn4Var.i.setX(A + (mn4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                mn4Var.l.setAlpha(f4);
                mn4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = te4.A(f2, f3, f, f3);
                mn4Var.getClass();
                mn4Var.i.setX(A2 + (mn4Var.f.getWidth() - i));
                mn4Var.l.setAlpha(f);
                mn4Var.j.setAlpha(f);
                break;
        }
    }
}
