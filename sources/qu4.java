// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qu4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ yu4 e;

    public /* synthetic */ qu4(yu4 yu4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = yu4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        yu4 yu4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = yu4Var.f;
                yu4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (yu4Var.M) {
                    yu4Var.f.setY(f2 - r4.getHeight());
                    yu4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = yu4Var.f;
                yu4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                yu4Var.f.setX(f2 - r5.getWidth());
                yu4Var.g.setX(r5.getWidth() - i);
                yu4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = yu4Var.f;
                yu4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (yu4Var.M) {
                    yu4Var.f.setY(f2 - (r4.getHeight() - i));
                    yu4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = yu4Var.f;
                yu4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                yu4Var.f.setX(f2 - r5.getWidth());
                yu4Var.g.setX(r5.getWidth() - i2);
                yu4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ qu4(yu4 yu4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = yu4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
