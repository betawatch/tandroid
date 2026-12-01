// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class d53 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ h53 e;

    public /* synthetic */ d53(h53 h53Var, jr6 jr6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = h53Var;
        this.b = jr6Var;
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
        jr6 jr6Var = this.b;
        h53 h53Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                h53Var.l(false);
                CropAreaView cropAreaView = h53Var.a;
                if (jr6Var != null) {
                    float f5 = jr6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        g53 g53Var = h53Var.N;
                        if (g53Var != null) {
                            g53Var.a0(true);
                        }
                    }
                    h53Var.setFreeform(jr6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = jr6Var.k;
                    if (i3 == 90 || i3 == 270) {
                        aspectRatio = 1.0f / aspectRatio;
                        f53 f53Var = h53Var.M;
                        f = f53Var.b;
                        f2 = f53Var.a;
                        i2 = i;
                        i = i2;
                    } else {
                        f53 f53Var2 = h53Var.M;
                        f = f53Var2.a;
                        f2 = f53Var2.b;
                    }
                    if (!h53Var.y || cropAreaView.getLockAspectRatio() <= 0.0f) {
                        cropAreaView.e(h53Var.getCurrentWidth(), h53Var.getCurrentHeight(), (((float) i3) + h53Var.M.g) % 180.0f != 0.0f, h53Var.y);
                    } else {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    }
                    h53Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * jr6Var.e) / jr6Var.f);
                    f53 f53Var3 = h53Var.M;
                    f53Var3.j = jr6Var.l;
                    f53Var3.e(jr6Var.d);
                    f53 f53Var4 = h53Var.M;
                    float f6 = jr6Var.a * i;
                    float f7 = f53Var4.f;
                    f53Var4.g(f6 * f7, jr6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    f53 f53Var5 = h53Var.M;
                    f53Var5.f(jr6Var.c * (max / f53Var5.f), 0.0f, 0.0f);
                    h53Var.r(false);
                    g53 g53Var2 = h53Var.N;
                    if (g53Var2 != null) {
                        g53Var2.r0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            default:
                h53Var.l(false);
                CropAreaView cropAreaView2 = h53Var.a;
                if (jr6Var != null) {
                    float f8 = jr6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        g53 g53Var3 = h53Var.N;
                        if (g53Var3 != null) {
                            g53Var3.a0(true);
                        }
                    }
                    h53Var.setFreeform(jr6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = jr6Var.k;
                    if (i4 == 90 || i4 == 270) {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        f53 f53Var6 = h53Var.M;
                        f3 = f53Var6.b;
                        f4 = f53Var6.a;
                        i2 = i;
                        i = i2;
                    } else {
                        f53 f53Var7 = h53Var.M;
                        f3 = f53Var7.a;
                        f4 = f53Var7.b;
                    }
                    if (!h53Var.y || cropAreaView2.getLockAspectRatio() <= 0.0f) {
                        cropAreaView2.e(h53Var.getCurrentWidth(), h53Var.getCurrentHeight(), (((float) i4) + h53Var.M.g) % 180.0f != 0.0f, h53Var.y);
                    } else {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    }
                    h53Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * jr6Var.e) / jr6Var.f);
                    f53 f53Var8 = h53Var.M;
                    f53Var8.j = jr6Var.l;
                    f53Var8.e(jr6Var.d);
                    f53 f53Var9 = h53Var.M;
                    float f9 = jr6Var.a * i;
                    float f10 = f53Var9.f;
                    f53Var9.g(f9 * f10, jr6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    f53 f53Var10 = h53Var.M;
                    f53Var10.f(jr6Var.c * (max2 / f53Var10.f), 0.0f, 0.0f);
                    h53Var.r(false);
                    g53 g53Var4 = h53Var.N;
                    if (g53Var4 != null) {
                        g53Var4.r0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return false;
    }
}
