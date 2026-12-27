// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p83 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x07 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ t83 e;

    public /* synthetic */ p83(t83 t83Var, x07 x07Var, int i, int i2, byte b) {
        this.a = b;
        this.e = t83Var;
        this.b = x07Var;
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
        x07 x07Var = this.b;
        t83 t83Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                t83Var.l(false);
                CropAreaView cropAreaView = t83Var.a;
                if (x07Var != null) {
                    float f5 = x07Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        s83 s83Var = t83Var.Q;
                        if (s83Var != null) {
                            s83Var.Y(true);
                        }
                    }
                    t83Var.setFreeform(x07Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = x07Var.k;
                    if (i3 == 90 || i3 == 270) {
                        aspectRatio = 1.0f / aspectRatio;
                        r83 r83Var = t83Var.P;
                        f = r83Var.b;
                        f2 = r83Var.a;
                        i2 = i;
                        i = i2;
                    } else {
                        r83 r83Var2 = t83Var.P;
                        f = r83Var2.a;
                        f2 = r83Var2.b;
                    }
                    if (!t83Var.y || cropAreaView.getLockAspectRatio() <= 0.0f) {
                        cropAreaView.e(t83Var.getCurrentWidth(), t83Var.getCurrentHeight(), (((float) i3) + t83Var.P.g) % 180.0f != 0.0f, t83Var.y);
                    } else {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    }
                    t83Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * x07Var.e) / x07Var.f);
                    r83 r83Var3 = t83Var.P;
                    r83Var3.j = x07Var.l;
                    r83Var3.e(x07Var.d);
                    r83 r83Var4 = t83Var.P;
                    float f6 = x07Var.a * i;
                    float f7 = r83Var4.f;
                    r83Var4.g(f6 * f7, x07Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    r83 r83Var5 = t83Var.P;
                    r83Var5.f(x07Var.c * (max / r83Var5.f), 0.0f, 0.0f);
                    t83Var.r(false);
                    s83 s83Var2 = t83Var.Q;
                    if (s83Var2 != null) {
                        s83Var2.v0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            default:
                t83Var.l(false);
                CropAreaView cropAreaView2 = t83Var.a;
                if (x07Var != null) {
                    float f8 = x07Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        s83 s83Var3 = t83Var.Q;
                        if (s83Var3 != null) {
                            s83Var3.Y(true);
                        }
                    }
                    t83Var.setFreeform(x07Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = x07Var.k;
                    if (i4 == 90 || i4 == 270) {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        r83 r83Var6 = t83Var.P;
                        f3 = r83Var6.b;
                        f4 = r83Var6.a;
                        i2 = i;
                        i = i2;
                    } else {
                        r83 r83Var7 = t83Var.P;
                        f3 = r83Var7.a;
                        f4 = r83Var7.b;
                    }
                    if (!t83Var.y || cropAreaView2.getLockAspectRatio() <= 0.0f) {
                        cropAreaView2.e(t83Var.getCurrentWidth(), t83Var.getCurrentHeight(), (((float) i4) + t83Var.P.g) % 180.0f != 0.0f, t83Var.y);
                    } else {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    }
                    t83Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * x07Var.e) / x07Var.f);
                    r83 r83Var8 = t83Var.P;
                    r83Var8.j = x07Var.l;
                    r83Var8.e(x07Var.d);
                    r83 r83Var9 = t83Var.P;
                    float f9 = x07Var.a * i;
                    float f10 = r83Var9.f;
                    r83Var9.g(f9 * f10, x07Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    r83 r83Var10 = t83Var.P;
                    r83Var10.f(x07Var.c * (max2 / r83Var10.f), 0.0f, 0.0f);
                    t83Var.r(false);
                    s83 s83Var4 = t83Var.Q;
                    if (s83Var4 != null) {
                        s83Var4.v0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return false;
    }
}
