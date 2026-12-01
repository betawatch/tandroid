// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bo4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ jo4 e;

    public /* synthetic */ bo4(jo4 jo4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = jo4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        jo4 jo4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = jo4Var.f;
                jo4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (jo4Var.M) {
                    jo4Var.f.setY(f2 - r4.getHeight());
                    jo4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = jo4Var.f;
                jo4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                jo4Var.f.setX(f2 - r5.getWidth());
                jo4Var.g.setX(r5.getWidth() - i);
                jo4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = jo4Var.f;
                jo4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (jo4Var.M) {
                    jo4Var.f.setY(f2 - (r4.getHeight() - i));
                    jo4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = jo4Var.f;
                jo4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                jo4Var.f.setX(f2 - r5.getWidth());
                jo4Var.g.setX(r5.getWidth() - i2);
                jo4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ bo4(jo4 jo4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = jo4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
