// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pm4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ wm4 e;

    public /* synthetic */ pm4(wm4 wm4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = wm4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        wm4 wm4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = vd4.A(f2, f3, f, f3);
                wm4Var.getClass();
                wm4Var.i.setX(A + (wm4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                wm4Var.l.setAlpha(f4);
                wm4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = vd4.A(f2, f3, f, f3);
                wm4Var.getClass();
                wm4Var.i.setX(A2 + (wm4Var.f.getWidth() - i));
                wm4Var.l.setAlpha(f);
                wm4Var.j.setAlpha(f);
                break;
        }
    }
}
