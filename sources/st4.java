// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class st4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ au4 e;

    public /* synthetic */ st4(au4 au4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = au4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        au4 au4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = au4Var.f;
                au4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (au4Var.M) {
                    au4Var.f.setY(f2 - r4.getHeight());
                    au4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = au4Var.f;
                au4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                au4Var.f.setX(f2 - r5.getWidth());
                au4Var.g.setX(r5.getWidth() - i);
                au4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = au4Var.f;
                au4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (au4Var.M) {
                    au4Var.f.setY(f2 - (r4.getHeight() - i));
                    au4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = au4Var.f;
                au4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                au4Var.f.setX(f2 - r5.getWidth());
                au4Var.g.setX(r5.getWidth() - i2);
                au4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ st4(au4 au4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = au4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
