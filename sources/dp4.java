// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ lp4 e;

    public /* synthetic */ dp4(lp4 lp4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = lp4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        lp4 lp4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = lp4Var.f;
                lp4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (lp4Var.M) {
                    lp4Var.f.setY(f2 - r4.getHeight());
                    lp4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = lp4Var.f;
                lp4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                lp4Var.f.setX(f2 - r5.getWidth());
                lp4Var.g.setX(r5.getWidth() - i);
                lp4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = lp4Var.f;
                lp4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (lp4Var.M) {
                    lp4Var.f.setY(f2 - (r4.getHeight() - i));
                    lp4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = lp4Var.f;
                lp4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                lp4Var.f.setX(f2 - r5.getWidth());
                lp4Var.g.setX(r5.getWidth() - i2);
                lp4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ dp4(lp4 lp4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = lp4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
