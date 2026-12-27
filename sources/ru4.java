// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ru4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ zu4 e;

    public /* synthetic */ ru4(zu4 zu4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = zu4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        zu4 zu4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = zu4Var.f;
                zu4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (zu4Var.M) {
                    zu4Var.f.setY(f2 - r4.getHeight());
                    zu4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = zu4Var.f;
                zu4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                zu4Var.f.setX(f2 - r5.getWidth());
                zu4Var.g.setX(r5.getWidth() - i);
                zu4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = zu4Var.f;
                zu4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (zu4Var.M) {
                    zu4Var.f.setY(f2 - (r4.getHeight() - i));
                    zu4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = zu4Var.f;
                zu4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                zu4Var.f.setX(f2 - r5.getWidth());
                zu4Var.g.setX(r5.getWidth() - i2);
                zu4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ ru4(zu4 zu4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = zu4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
