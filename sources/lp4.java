// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ tp4 e;

    public /* synthetic */ lp4(tp4 tp4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = tp4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        tp4 tp4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = tp4Var.f;
                tp4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (tp4Var.M) {
                    tp4Var.f.setY(f2 - r4.getHeight());
                    tp4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = tp4Var.f;
                tp4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                tp4Var.f.setX(f2 - r5.getWidth());
                tp4Var.g.setX(r5.getWidth() - i);
                tp4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = tp4Var.f;
                tp4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (tp4Var.M) {
                    tp4Var.f.setY(f2 - (r4.getHeight() - i));
                    tp4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = tp4Var.f;
                tp4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                tp4Var.f.setX(f2 - r5.getWidth());
                tp4Var.g.setX(r5.getWidth() - i2);
                tp4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ lp4(tp4 tp4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = tp4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
