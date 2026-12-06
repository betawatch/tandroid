// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ np4 e;

    public /* synthetic */ gp4(np4 np4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = np4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        np4 np4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = xg4.A(f2, f3, f, f3);
                np4Var.getClass();
                np4Var.i.setX(A + (np4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                np4Var.l.setAlpha(f4);
                np4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = xg4.A(f2, f3, f, f3);
                np4Var.getClass();
                np4Var.i.setX(A2 + (np4Var.f.getWidth() - i));
                np4Var.l.setAlpha(f);
                np4Var.j.setAlpha(f);
                break;
        }
    }
}
