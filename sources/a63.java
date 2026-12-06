// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a63 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ us6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ e63 e;

    public /* synthetic */ a63(e63 e63Var, us6 us6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = e63Var;
        this.b = us6Var;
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
        us6 us6Var = this.b;
        e63 e63Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                e63Var.l(false);
                CropAreaView cropAreaView = e63Var.a;
                if (us6Var != null) {
                    float f5 = us6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        d63 d63Var = e63Var.N;
                        if (d63Var != null) {
                            d63Var.j0(true);
                        }
                    }
                    e63Var.setFreeform(us6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = us6Var.k;
                    if (i3 == 90 || i3 == 270) {
                        aspectRatio = 1.0f / aspectRatio;
                        c63 c63Var = e63Var.M;
                        f = c63Var.b;
                        f2 = c63Var.a;
                        i2 = i;
                        i = i2;
                    } else {
                        c63 c63Var2 = e63Var.M;
                        f = c63Var2.a;
                        f2 = c63Var2.b;
                    }
                    if (!e63Var.y || cropAreaView.getLockAspectRatio() <= 0.0f) {
                        cropAreaView.e(e63Var.getCurrentWidth(), e63Var.getCurrentHeight(), (((float) i3) + e63Var.M.g) % 180.0f != 0.0f, e63Var.y);
                    } else {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    }
                    e63Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * us6Var.e) / us6Var.f);
                    c63 c63Var3 = e63Var.M;
                    c63Var3.j = us6Var.l;
                    c63Var3.e(us6Var.d);
                    c63 c63Var4 = e63Var.M;
                    float f6 = us6Var.a * i;
                    float f7 = c63Var4.f;
                    c63Var4.g(f6 * f7, us6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    c63 c63Var5 = e63Var.M;
                    c63Var5.f(us6Var.c * (max / c63Var5.f), 0.0f, 0.0f);
                    e63Var.r(false);
                    d63 d63Var2 = e63Var.N;
                    if (d63Var2 != null) {
                        d63Var2.z0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            default:
                e63Var.l(false);
                CropAreaView cropAreaView2 = e63Var.a;
                if (us6Var != null) {
                    float f8 = us6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        d63 d63Var3 = e63Var.N;
                        if (d63Var3 != null) {
                            d63Var3.j0(true);
                        }
                    }
                    e63Var.setFreeform(us6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = us6Var.k;
                    if (i4 == 90 || i4 == 270) {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        c63 c63Var6 = e63Var.M;
                        f3 = c63Var6.b;
                        f4 = c63Var6.a;
                        i2 = i;
                        i = i2;
                    } else {
                        c63 c63Var7 = e63Var.M;
                        f3 = c63Var7.a;
                        f4 = c63Var7.b;
                    }
                    if (!e63Var.y || cropAreaView2.getLockAspectRatio() <= 0.0f) {
                        cropAreaView2.e(e63Var.getCurrentWidth(), e63Var.getCurrentHeight(), (((float) i4) + e63Var.M.g) % 180.0f != 0.0f, e63Var.y);
                    } else {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    }
                    e63Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * us6Var.e) / us6Var.f);
                    c63 c63Var8 = e63Var.M;
                    c63Var8.j = us6Var.l;
                    c63Var8.e(us6Var.d);
                    c63 c63Var9 = e63Var.M;
                    float f9 = us6Var.a * i;
                    float f10 = c63Var9.f;
                    c63Var9.g(f9 * f10, us6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    c63 c63Var10 = e63Var.M;
                    c63Var10.f(us6Var.c * (max2 / c63Var10.f), 0.0f, 0.0f);
                    e63Var.r(false);
                    d63 d63Var4 = e63Var.N;
                    if (d63Var4 != null) {
                        d63Var4.z0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return false;
    }
}
