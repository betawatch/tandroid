// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s63 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ w63 e;

    public /* synthetic */ s63(w63 w63Var, ku6 ku6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = w63Var;
        this.b = ku6Var;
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
        ku6 ku6Var = this.b;
        w63 w63Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                w63Var.l(false);
                CropAreaView cropAreaView = w63Var.a;
                if (ku6Var != null) {
                    float f5 = ku6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        v63 v63Var = w63Var.N;
                        if (v63Var != null) {
                            v63Var.q1(true);
                        }
                    }
                    w63Var.setFreeform(ku6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = ku6Var.k;
                    if (i3 == 90 || i3 == 270) {
                        aspectRatio = 1.0f / aspectRatio;
                        u63 u63Var = w63Var.M;
                        f = u63Var.b;
                        f2 = u63Var.a;
                        i2 = i;
                        i = i2;
                    } else {
                        u63 u63Var2 = w63Var.M;
                        f = u63Var2.a;
                        f2 = u63Var2.b;
                    }
                    if (!w63Var.y || cropAreaView.getLockAspectRatio() <= 0.0f) {
                        cropAreaView.e(w63Var.getCurrentWidth(), w63Var.getCurrentHeight(), (((float) i3) + w63Var.M.g) % 180.0f != 0.0f, w63Var.y);
                    } else {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    }
                    w63Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * ku6Var.e) / ku6Var.f);
                    u63 u63Var3 = w63Var.M;
                    u63Var3.j = ku6Var.l;
                    u63Var3.e(ku6Var.d);
                    u63 u63Var4 = w63Var.M;
                    float f6 = ku6Var.a * i;
                    float f7 = u63Var4.f;
                    u63Var4.g(f6 * f7, ku6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    u63 u63Var5 = w63Var.M;
                    u63Var5.f(ku6Var.c * (max / u63Var5.f), 0.0f, 0.0f);
                    w63Var.r(false);
                    v63 v63Var2 = w63Var.N;
                    if (v63Var2 != null) {
                        v63Var2.g2(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            default:
                w63Var.l(false);
                CropAreaView cropAreaView2 = w63Var.a;
                if (ku6Var != null) {
                    float f8 = ku6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        v63 v63Var3 = w63Var.N;
                        if (v63Var3 != null) {
                            v63Var3.q1(true);
                        }
                    }
                    w63Var.setFreeform(ku6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = ku6Var.k;
                    if (i4 == 90 || i4 == 270) {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        u63 u63Var6 = w63Var.M;
                        f3 = u63Var6.b;
                        f4 = u63Var6.a;
                        i2 = i;
                        i = i2;
                    } else {
                        u63 u63Var7 = w63Var.M;
                        f3 = u63Var7.a;
                        f4 = u63Var7.b;
                    }
                    if (!w63Var.y || cropAreaView2.getLockAspectRatio() <= 0.0f) {
                        cropAreaView2.e(w63Var.getCurrentWidth(), w63Var.getCurrentHeight(), (((float) i4) + w63Var.M.g) % 180.0f != 0.0f, w63Var.y);
                    } else {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    }
                    w63Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * ku6Var.e) / ku6Var.f);
                    u63 u63Var8 = w63Var.M;
                    u63Var8.j = ku6Var.l;
                    u63Var8.e(ku6Var.d);
                    u63 u63Var9 = w63Var.M;
                    float f9 = ku6Var.a * i;
                    float f10 = u63Var9.f;
                    u63Var9.g(f9 * f10, ku6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    u63 u63Var10 = w63Var.M;
                    u63Var10.f(ku6Var.c * (max2 / u63Var10.f), 0.0f, 0.0f);
                    w63Var.r(false);
                    v63 v63Var4 = w63Var.N;
                    if (v63Var4 != null) {
                        v63Var4.g2(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return false;
    }
}
