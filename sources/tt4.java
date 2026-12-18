// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tt4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ au4 e;

    public /* synthetic */ tt4(au4 au4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = au4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        au4 au4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = nk4.z(f2, f3, f, f3);
                au4Var.getClass();
                au4Var.i.setX(z + (au4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                au4Var.l.setAlpha(f4);
                au4Var.j.setAlpha(f4);
                break;
            default:
                float z2 = nk4.z(f2, f3, f, f3);
                au4Var.getClass();
                au4Var.i.setX(z2 + (au4Var.f.getWidth() - i));
                au4Var.l.setAlpha(f);
                au4Var.j.setAlpha(f);
                break;
        }
    }
}
