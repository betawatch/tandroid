// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class uo4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ cp4 e;

    public /* synthetic */ uo4(cp4 cp4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = cp4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        cp4 cp4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = cp4Var.f;
                cp4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (cp4Var.M) {
                    cp4Var.f.setY(f2 - r4.getHeight());
                    cp4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = cp4Var.f;
                cp4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                cp4Var.f.setX(f2 - r5.getWidth());
                cp4Var.g.setX(r5.getWidth() - i);
                cp4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = cp4Var.f;
                cp4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (cp4Var.M) {
                    cp4Var.f.setY(f2 - (r4.getHeight() - i));
                    cp4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = cp4Var.f;
                cp4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                cp4Var.f.setX(f2 - r5.getWidth());
                cp4Var.g.setX(r5.getWidth() - i2);
                cp4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ uo4(cp4 cp4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = cp4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
