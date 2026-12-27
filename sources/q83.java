// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q83 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l17 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ u83 e;

    public /* synthetic */ q83(u83 u83Var, l17 l17Var, int i, int i2, byte b) {
        this.a = b;
        this.e = u83Var;
        this.b = l17Var;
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
        l17 l17Var = this.b;
        u83 u83Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                u83Var.l(false);
                CropAreaView cropAreaView = u83Var.a;
                if (l17Var != null) {
                    float f5 = l17Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        t83 t83Var = u83Var.Q;
                        if (t83Var != null) {
                            t83Var.Y(true);
                        }
                    }
                    u83Var.setFreeform(l17Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = l17Var.k;
                    if (i3 == 90 || i3 == 270) {
                        aspectRatio = 1.0f / aspectRatio;
                        s83 s83Var = u83Var.P;
                        f = s83Var.b;
                        f2 = s83Var.a;
                        i2 = i;
                        i = i2;
                    } else {
                        s83 s83Var2 = u83Var.P;
                        f = s83Var2.a;
                        f2 = s83Var2.b;
                    }
                    if (!u83Var.y || cropAreaView.getLockAspectRatio() <= 0.0f) {
                        cropAreaView.e(u83Var.getCurrentWidth(), u83Var.getCurrentHeight(), (((float) i3) + u83Var.P.g) % 180.0f != 0.0f, u83Var.y);
                    } else {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    }
                    u83Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * l17Var.e) / l17Var.f);
                    s83 s83Var3 = u83Var.P;
                    s83Var3.j = l17Var.l;
                    s83Var3.e(l17Var.d);
                    s83 s83Var4 = u83Var.P;
                    float f6 = l17Var.a * i;
                    float f7 = s83Var4.f;
                    s83Var4.g(f6 * f7, l17Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    s83 s83Var5 = u83Var.P;
                    s83Var5.f(l17Var.c * (max / s83Var5.f), 0.0f, 0.0f);
                    u83Var.r(false);
                    t83 t83Var2 = u83Var.Q;
                    if (t83Var2 != null) {
                        t83Var2.v0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            default:
                u83Var.l(false);
                CropAreaView cropAreaView2 = u83Var.a;
                if (l17Var != null) {
                    float f8 = l17Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        t83 t83Var3 = u83Var.Q;
                        if (t83Var3 != null) {
                            t83Var3.Y(true);
                        }
                    }
                    u83Var.setFreeform(l17Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = l17Var.k;
                    if (i4 == 90 || i4 == 270) {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        s83 s83Var6 = u83Var.P;
                        f3 = s83Var6.b;
                        f4 = s83Var6.a;
                        i2 = i;
                        i = i2;
                    } else {
                        s83 s83Var7 = u83Var.P;
                        f3 = s83Var7.a;
                        f4 = s83Var7.b;
                    }
                    if (!u83Var.y || cropAreaView2.getLockAspectRatio() <= 0.0f) {
                        cropAreaView2.e(u83Var.getCurrentWidth(), u83Var.getCurrentHeight(), (((float) i4) + u83Var.P.g) % 180.0f != 0.0f, u83Var.y);
                    } else {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    }
                    u83Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * l17Var.e) / l17Var.f);
                    s83 s83Var8 = u83Var.P;
                    s83Var8.j = l17Var.l;
                    s83Var8.e(l17Var.d);
                    s83 s83Var9 = u83Var.P;
                    float f9 = l17Var.a * i;
                    float f10 = s83Var9.f;
                    s83Var9.g(f9 * f10, l17Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    s83 s83Var10 = u83Var.P;
                    s83Var10.f(l17Var.c * (max2 / s83Var10.f), 0.0f, 0.0f);
                    u83Var.r(false);
                    t83 t83Var4 = u83Var.Q;
                    if (t83Var4 != null) {
                        t83Var4.v0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return false;
    }
}
