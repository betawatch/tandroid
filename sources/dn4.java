// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dn4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ ln4 e;

    public /* synthetic */ dn4(ln4 ln4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = ln4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        ln4 ln4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = ln4Var.f;
                ln4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (ln4Var.M) {
                    ln4Var.f.setY(f2 - r4.getHeight());
                    ln4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = ln4Var.f;
                ln4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                ln4Var.f.setX(f2 - r5.getWidth());
                ln4Var.g.setX(r5.getWidth() - i);
                ln4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = ln4Var.f;
                ln4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (ln4Var.M) {
                    ln4Var.f.setY(f2 - (r4.getHeight() - i));
                    ln4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = ln4Var.f;
                ln4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                ln4Var.f.setX(f2 - r5.getWidth());
                ln4Var.g.setX(r5.getWidth() - i2);
                ln4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ dn4(ln4 ln4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = ln4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
