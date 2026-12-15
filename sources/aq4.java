// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class aq4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ hq4 e;

    public /* synthetic */ aq4(hq4 hq4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = hq4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        hq4 hq4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = jo4.z(f2, f3, f, f3);
                hq4Var.getClass();
                hq4Var.i.setX(z + (hq4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                hq4Var.l.setAlpha(f4);
                hq4Var.j.setAlpha(f4);
                break;
            default:
                float z2 = jo4.z(f2, f3, f, f3);
                hq4Var.getClass();
                hq4Var.i.setX(z2 + (hq4Var.f.getWidth() - i));
                hq4Var.l.setAlpha(f);
                hq4Var.j.setAlpha(f);
                break;
        }
    }
}
