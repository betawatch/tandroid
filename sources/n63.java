// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class n63 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ r63 e;

    public /* synthetic */ n63(r63 r63Var, ov6 ov6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = r63Var;
        this.b = ov6Var;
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
        ov6 ov6Var = this.b;
        r63 r63Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                r63Var.l(false);
                CropAreaView cropAreaView = r63Var.a;
                if (ov6Var != null) {
                    float f5 = ov6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        q63 q63Var = r63Var.N;
                        if (q63Var != null) {
                            q63Var.C0(true);
                        }
                    }
                    r63Var.setFreeform(ov6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = ov6Var.k;
                    if (i3 == 90 || i3 == 270) {
                        aspectRatio = 1.0f / aspectRatio;
                        p63 p63Var = r63Var.M;
                        f = p63Var.b;
                        f2 = p63Var.a;
                        i2 = i;
                        i = i2;
                    } else {
                        p63 p63Var2 = r63Var.M;
                        f = p63Var2.a;
                        f2 = p63Var2.b;
                    }
                    if (!r63Var.y || cropAreaView.getLockAspectRatio() <= 0.0f) {
                        cropAreaView.e(r63Var.getCurrentWidth(), r63Var.getCurrentHeight(), (((float) i3) + r63Var.M.g) % 180.0f != 0.0f, r63Var.y);
                    } else {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    }
                    r63Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * ov6Var.e) / ov6Var.f);
                    p63 p63Var3 = r63Var.M;
                    p63Var3.j = ov6Var.l;
                    p63Var3.e(ov6Var.d);
                    p63 p63Var4 = r63Var.M;
                    float f6 = ov6Var.a * i;
                    float f7 = p63Var4.f;
                    p63Var4.g(f6 * f7, ov6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    p63 p63Var5 = r63Var.M;
                    p63Var5.f(ov6Var.c * (max / p63Var5.f), 0.0f, 0.0f);
                    r63Var.r(false);
                    q63 q63Var2 = r63Var.N;
                    if (q63Var2 != null) {
                        q63Var2.M0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            default:
                r63Var.l(false);
                CropAreaView cropAreaView2 = r63Var.a;
                if (ov6Var != null) {
                    float f8 = ov6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        q63 q63Var3 = r63Var.N;
                        if (q63Var3 != null) {
                            q63Var3.C0(true);
                        }
                    }
                    r63Var.setFreeform(ov6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = ov6Var.k;
                    if (i4 == 90 || i4 == 270) {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        p63 p63Var6 = r63Var.M;
                        f3 = p63Var6.b;
                        f4 = p63Var6.a;
                        i2 = i;
                        i = i2;
                    } else {
                        p63 p63Var7 = r63Var.M;
                        f3 = p63Var7.a;
                        f4 = p63Var7.b;
                    }
                    if (!r63Var.y || cropAreaView2.getLockAspectRatio() <= 0.0f) {
                        cropAreaView2.e(r63Var.getCurrentWidth(), r63Var.getCurrentHeight(), (((float) i4) + r63Var.M.g) % 180.0f != 0.0f, r63Var.y);
                    } else {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    }
                    r63Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * ov6Var.e) / ov6Var.f);
                    p63 p63Var8 = r63Var.M;
                    p63Var8.j = ov6Var.l;
                    p63Var8.e(ov6Var.d);
                    p63 p63Var9 = r63Var.M;
                    float f9 = ov6Var.a * i;
                    float f10 = p63Var9.f;
                    p63Var9.g(f9 * f10, ov6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    p63 p63Var10 = r63Var.M;
                    p63Var10.f(ov6Var.c * (max2 / p63Var10.f), 0.0f, 0.0f);
                    r63Var.r(false);
                    q63 q63Var4 = r63Var.N;
                    if (q63Var4 != null) {
                        q63Var4.M0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return false;
    }
}
