// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tq4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ br4 e;

    public /* synthetic */ tq4(br4 br4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = br4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        br4 br4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = br4Var.f;
                br4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (br4Var.M) {
                    br4Var.f.setY(f2 - r4.getHeight());
                    br4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = br4Var.f;
                br4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                br4Var.f.setX(f2 - r5.getWidth());
                br4Var.g.setX(r5.getWidth() - i);
                br4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = br4Var.f;
                br4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (br4Var.M) {
                    br4Var.f.setY(f2 - (r4.getHeight() - i));
                    br4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = br4Var.f;
                br4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                br4Var.f.setX(f2 - r5.getWidth());
                br4Var.g.setX(r5.getWidth() - i2);
                br4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ tq4(br4 br4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = br4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
