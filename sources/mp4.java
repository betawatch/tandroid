// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ tp4 e;

    public /* synthetic */ mp4(tp4 tp4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = tp4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        tp4 tp4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = bh4.A(f2, f3, f, f3);
                tp4Var.getClass();
                tp4Var.i.setX(A + (tp4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                tp4Var.l.setAlpha(f4);
                tp4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = bh4.A(f2, f3, f, f3);
                tp4Var.getClass();
                tp4Var.i.setX(A2 + (tp4Var.f.getWidth() - i));
                tp4Var.l.setAlpha(f);
                tp4Var.j.setAlpha(f);
                break;
        }
    }
}
