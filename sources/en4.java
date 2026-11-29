// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class en4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ mn4 e;

    public /* synthetic */ en4(mn4 mn4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = mn4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        mn4 mn4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = mn4Var.f;
                mn4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (mn4Var.M) {
                    mn4Var.f.setY(f2 - r4.getHeight());
                    mn4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = mn4Var.f;
                mn4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                mn4Var.f.setX(f2 - r5.getWidth());
                mn4Var.g.setX(r5.getWidth() - i);
                mn4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = mn4Var.f;
                mn4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (mn4Var.M) {
                    mn4Var.f.setY(f2 - (r4.getHeight() - i));
                    mn4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = mn4Var.f;
                mn4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                mn4Var.f.setX(f2 - r5.getWidth());
                mn4Var.g.setX(r5.getWidth() - i2);
                mn4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ en4(mn4 mn4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = mn4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
