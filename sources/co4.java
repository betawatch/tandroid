// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class co4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ jo4 e;

    public /* synthetic */ co4(jo4 jo4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = jo4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        jo4 jo4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = of4.A(f2, f3, f, f3);
                jo4Var.getClass();
                jo4Var.i.setX(A + (jo4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                jo4Var.l.setAlpha(f4);
                jo4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = of4.A(f2, f3, f, f3);
                jo4Var.getClass();
                jo4Var.i.setX(A2 + (jo4Var.f.getWidth() - i));
                jo4Var.l.setAlpha(f);
                jo4Var.j.setAlpha(f);
                break;
        }
    }
}
