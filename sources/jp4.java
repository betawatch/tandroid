// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ rp4 e;

    public /* synthetic */ jp4(rp4 rp4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = rp4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        rp4 rp4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = rp4Var.f;
                rp4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (rp4Var.M) {
                    rp4Var.f.setY(f2 - r4.getHeight());
                    rp4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = rp4Var.f;
                rp4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                rp4Var.f.setX(f2 - r5.getWidth());
                rp4Var.g.setX(r5.getWidth() - i);
                rp4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = rp4Var.f;
                rp4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (rp4Var.M) {
                    rp4Var.f.setY(f2 - (r4.getHeight() - i));
                    rp4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = rp4Var.f;
                rp4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                rp4Var.f.setX(f2 - r5.getWidth());
                rp4Var.g.setX(r5.getWidth() - i2);
                rp4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ jp4(rp4 rp4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = rp4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
