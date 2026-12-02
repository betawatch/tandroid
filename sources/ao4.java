// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ao4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ io4 e;

    public /* synthetic */ ao4(io4 io4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = io4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        io4 io4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = io4Var.f;
                io4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (io4Var.M) {
                    io4Var.f.setY(f2 - r4.getHeight());
                    io4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = io4Var.f;
                io4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                io4Var.f.setX(f2 - r5.getWidth());
                io4Var.g.setX(r5.getWidth() - i);
                io4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = io4Var.f;
                io4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (io4Var.M) {
                    io4Var.f.setY(f2 - (r4.getHeight() - i));
                    io4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = io4Var.f;
                io4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                io4Var.f.setX(f2 - r5.getWidth());
                io4Var.g.setX(r5.getWidth() - i2);
                io4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ ao4(io4 io4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = io4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
