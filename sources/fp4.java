// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ np4 e;

    public /* synthetic */ fp4(np4 np4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = np4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        np4 np4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = np4Var.f;
                np4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (np4Var.M) {
                    np4Var.f.setY(f2 - r4.getHeight());
                    np4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = np4Var.f;
                np4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                np4Var.f.setX(f2 - r5.getWidth());
                np4Var.g.setX(r5.getWidth() - i);
                np4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = np4Var.f;
                np4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (np4Var.M) {
                    np4Var.f.setY(f2 - (r4.getHeight() - i));
                    np4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = np4Var.f;
                np4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                np4Var.f.setX(f2 - r5.getWidth());
                np4Var.g.setX(r5.getWidth() - i2);
                np4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ fp4(np4 np4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = np4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
