// default package

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f83 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        mu4 mu4Var = (mu4) this.b;
        WindowManager.LayoutParams layoutParams = mu4Var.g;
        int i = (int) (mu4Var.i() * mu4Var.D);
        layoutParams.width = i;
        mu4Var.B = i;
        ev8 ev8Var = mu4Var.b;
        int R = ev8Var.R();
        int q0 = ev8Var.q0();
        float f = (R <= 0 || q0 <= 0) ? 0.5625f : q0 / R;
        int j = (int) (((int) (mu4.j(f) * f)) * mu4Var.D);
        layoutParams.height = j;
        mu4Var.C = j;
        mu4Var.v();
        mu4Var.a.b.d();
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                u83 u83Var = ((g83) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = u83Var.a;
                ImageView imageView = u83Var.b;
                if (u83Var.J) {
                    return true;
                }
                float f = u83Var.P.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                u83Var.P.f(scaleFactor, u83Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), u83Var.P.a() * (kl4.y((imageView.getHeight() - u83Var.H) - (!u83Var.r ? an.m : 0), u83Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                u83Var.r(false);
                return true;
            default:
                mu4 mu4Var = (mu4) obj;
                mu4Var.D = x0h.a(scaleGestureDetector.getScaleFactor() * mu4Var.D, 0.75f, mu4Var.E);
                mu4Var.B = (int) (mu4Var.i() * mu4Var.D);
                ev8 ev8Var = mu4Var.b;
                int R = ev8Var.R();
                int q0 = ev8Var.q0();
                float f2 = (R <= 0 || q0 <= 0) ? 0.5625f : q0 / R;
                mu4Var.C = (int) (((int) (mu4.j(f2) * f2)) * mu4Var.D);
                an.h3(new bp4(this, (byte) 7));
                float n = scaleGestureDetector.getFocusX() >= ((float) an.q.x) / 2.0f ? (r0 - mu4Var.B) - mu4.n() : mu4.n();
                z8b z8bVar = mu4Var.H;
                if (z8bVar.f) {
                    z8bVar.m.i = n;
                } else {
                    z8bVar.b = mu4Var.F;
                    z8bVar.c = true;
                    z8bVar.m.i = n;
                }
                z8bVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = mu4Var.C;
                float e = mu4.e(focusY2 - (f3 / 2.0f), f3);
                z8b z8bVar2 = mu4Var.I;
                if (z8bVar2.f) {
                    z8bVar2.m.i = e;
                } else {
                    z8bVar2.b = mu4Var.G;
                    z8bVar2.c = true;
                    z8bVar2.m.i = e;
                }
                z8bVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                mu4 mu4Var = (mu4) this.b;
                WindowManager.LayoutParams layoutParams = mu4Var.g;
                ev8 ev8Var = mu4Var.b;
                if (mu4Var.v) {
                    mu4Var.v = false;
                    mu4Var.S = false;
                    ev8Var.P();
                    an.r(mu4Var.U);
                }
                mu4Var.w = true;
                layoutParams.width = (int) (mu4Var.i() * mu4Var.E);
                int R = ev8Var.R();
                int q0 = ev8Var.q0();
                float f = (R <= 0 || q0 <= 0) ? 0.5625f : q0 / R;
                layoutParams.height = (int) (((int) (mu4.j(f) * f)) * mu4Var.E);
                mu4Var.v();
            case 0:
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 0:
                break;
            default:
                mu4 mu4Var = (mu4) this.b;
                ju4 c = ju4.c(mu4Var.d);
                c.a.edit().putFloat("scale_factor", mu4Var.D).apply();
                if (!mu4Var.H.f && !mu4Var.I.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    hu4 hu4Var = new hu4(this, arrayList);
                    z8b z8bVar = mu4Var.H;
                    if (z8bVar.f) {
                        z8bVar.a(hu4Var);
                    } else {
                        arrayList.add(z8bVar);
                    }
                    z8b z8bVar2 = mu4Var.I;
                    if (!z8bVar2.f) {
                        arrayList.add(z8bVar2);
                        break;
                    } else {
                        z8bVar2.a(hu4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
