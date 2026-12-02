// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bo4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ io4 e;

    public /* synthetic */ bo4(io4 io4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = io4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        io4 io4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = nf4.A(f2, f3, f, f3);
                io4Var.getClass();
                io4Var.i.setX(A + (io4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                io4Var.l.setAlpha(f4);
                io4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = nf4.A(f2, f3, f, f3);
                io4Var.getClass();
                io4Var.i.setX(A2 + (io4Var.f.getWidth() - i));
                io4Var.l.setAlpha(f);
                io4Var.j.setAlpha(f);
                break;
        }
    }
}
