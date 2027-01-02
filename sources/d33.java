// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d33 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ h33 e;

    public /* synthetic */ d33(h33 h33Var, op6 op6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = h33Var;
        this.b = op6Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        float f;
        float f2;
        float f3;
        float f4;
        byte b = this.a;
        op6 op6Var = this.b;
        h33 h33Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                h33Var.l(false);
                CropAreaView cropAreaView = h33Var.a;
                if (op6Var != null) {
                    float f5 = op6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        g33 g33Var = h33Var.Q;
                        if (g33Var != null) {
                            g33Var.R0(true);
                        }
                    }
                    h33Var.setFreeform(op6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = op6Var.k;
                    if (i3 == 90 || i3 == 270) {
                        aspectRatio = 1.0f / aspectRatio;
                        f33 f33Var = h33Var.P;
                        f = f33Var.b;
                        f2 = f33Var.a;
                        i2 = i;
                        i = i2;
                    } else {
                        f33 f33Var2 = h33Var.P;
                        f = f33Var2.a;
                        f2 = f33Var2.b;
                    }
                    if (!h33Var.y || cropAreaView.getLockAspectRatio() <= 0.0f) {
                        cropAreaView.e(h33Var.getCurrentWidth(), h33Var.getCurrentHeight(), (((float) i3) + h33Var.P.g) % 180.0f != 0.0f, h33Var.y);
                    } else {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    }
                    h33Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * op6Var.e) / op6Var.f);
                    f33 f33Var3 = h33Var.P;
                    f33Var3.j = op6Var.l;
                    f33Var3.e(op6Var.d);
                    f33 f33Var4 = h33Var.P;
                    float f6 = op6Var.a * i;
                    float f7 = f33Var4.f;
                    f33Var4.g(f6 * f7, op6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    f33 f33Var5 = h33Var.P;
                    f33Var5.f(op6Var.c * (max / f33Var5.f), 0.0f, 0.0f);
                    h33Var.r(false);
                    g33 g33Var2 = h33Var.Q;
                    if (g33Var2 != null) {
                        g33Var2.h2(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            default:
                h33Var.l(false);
                CropAreaView cropAreaView2 = h33Var.a;
                if (op6Var != null) {
                    float f8 = op6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        g33 g33Var3 = h33Var.Q;
                        if (g33Var3 != null) {
                            g33Var3.R0(true);
                        }
                    }
                    h33Var.setFreeform(op6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = op6Var.k;
                    if (i4 == 90 || i4 == 270) {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        f33 f33Var6 = h33Var.P;
                        f3 = f33Var6.b;
                        f4 = f33Var6.a;
                        i2 = i;
                        i = i2;
                    } else {
                        f33 f33Var7 = h33Var.P;
                        f3 = f33Var7.a;
                        f4 = f33Var7.b;
                    }
                    if (!h33Var.y || cropAreaView2.getLockAspectRatio() <= 0.0f) {
                        cropAreaView2.e(h33Var.getCurrentWidth(), h33Var.getCurrentHeight(), (((float) i4) + h33Var.P.g) % 180.0f != 0.0f, h33Var.y);
                    } else {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    }
                    h33Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * op6Var.e) / op6Var.f);
                    f33 f33Var8 = h33Var.P;
                    f33Var8.j = op6Var.l;
                    f33Var8.e(op6Var.d);
                    f33 f33Var9 = h33Var.P;
                    float f9 = op6Var.a * i;
                    float f10 = f33Var9.f;
                    f33Var9.g(f9 * f10, op6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    f33 f33Var10 = h33Var.P;
                    f33Var10.f(op6Var.c * (max2 / f33Var10.f), 0.0f, 0.0f);
                    h33Var.r(false);
                    g33 g33Var4 = h33Var.Q;
                    if (g33Var4 != null) {
                        g33Var4.h2(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return false;
    }
}
