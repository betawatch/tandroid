// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class to4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ bp4 e;

    public /* synthetic */ to4(bp4 bp4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = bp4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        bp4 bp4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = bp4Var.f;
                bp4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (bp4Var.M) {
                    bp4Var.f.setY(f2 - r4.getHeight());
                    bp4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = bp4Var.f;
                bp4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                bp4Var.f.setX(f2 - r5.getWidth());
                bp4Var.g.setX(r5.getWidth() - i);
                bp4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = bp4Var.f;
                bp4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (bp4Var.M) {
                    bp4Var.f.setY(f2 - (r4.getHeight() - i));
                    bp4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = bp4Var.f;
                bp4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                bp4Var.f.setX(f2 - r5.getWidth());
                bp4Var.g.setX(r5.getWidth() - i2);
                bp4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ to4(bp4 bp4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = bp4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
