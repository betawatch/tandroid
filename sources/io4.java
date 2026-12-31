// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class io4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ qo4 e;

    public /* synthetic */ io4(qo4 qo4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = qo4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        qo4 qo4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = qo4Var.f;
                qo4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (qo4Var.M) {
                    qo4Var.f.setY(f2 - r4.getHeight());
                    qo4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = qo4Var.f;
                qo4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                qo4Var.f.setX(f2 - r5.getWidth());
                qo4Var.g.setX(r5.getWidth() - i);
                qo4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = qo4Var.f;
                qo4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (qo4Var.M) {
                    qo4Var.f.setY(f2 - (r4.getHeight() - i));
                    qo4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = qo4Var.f;
                qo4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                qo4Var.f.setX(f2 - r5.getWidth());
                qo4Var.g.setX(r5.getWidth() - i2);
                qo4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ io4(qo4 qo4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = qo4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
