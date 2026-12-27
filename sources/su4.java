// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class su4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ zu4 e;

    public /* synthetic */ su4(zu4 zu4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = zu4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        zu4 zu4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = kl4.z(f2, f3, f, f3);
                zu4Var.getClass();
                zu4Var.i.setX(z + (zu4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                zu4Var.l.setAlpha(f4);
                zu4Var.j.setAlpha(f4);
                break;
            default:
                float z2 = kl4.z(f2, f3, f, f3);
                zu4Var.getClass();
                zu4Var.i.setX(z2 + (zu4Var.f.getWidth() - i));
                zu4Var.l.setAlpha(f);
                zu4Var.j.setAlpha(f);
                break;
        }
    }
}
