// default package

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class s43 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        xn4 xn4Var = (xn4) this.b;
        WindowManager.LayoutParams layoutParams = xn4Var.f;
        int i = (int) (xn4Var.i() * xn4Var.C);
        layoutParams.width = i;
        xn4Var.A = i;
        xi8 xi8Var = xn4Var.b;
        int R = xi8Var.R();
        int n0 = xi8Var.n0();
        float f = (R <= 0 || n0 <= 0) ? 0.5625f : n0 / R;
        int j = (int) (((int) (xn4.j(f) * f)) * xn4Var.C);
        layoutParams.height = j;
        xn4Var.B = j;
        xn4Var.v();
        xn4Var.a.b.d();
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                h53 h53Var = ((t43) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = h53Var.a;
                ImageView imageView = h53Var.b;
                if (h53Var.G) {
                    return true;
                }
                float f = h53Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                h53Var.M.f(scaleFactor, h53Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), h53Var.M.a() * (of4.y((imageView.getHeight() - h53Var.E) - (!h53Var.r ? gl.m : 0), h53Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                h53Var.r(false);
                return true;
            default:
                xn4 xn4Var = (xn4) obj;
                xn4Var.C = aze.a(scaleGestureDetector.getScaleFactor() * xn4Var.C, 0.75f, xn4Var.D);
                xn4Var.A = (int) (xn4Var.i() * xn4Var.C);
                xi8 xi8Var = xn4Var.b;
                int R = xi8Var.R();
                int n0 = xi8Var.n0();
                float f2 = (R <= 0 || n0 <= 0) ? 0.5625f : n0 / R;
                xn4Var.B = (int) (((int) (xn4.j(f2) * f2)) * xn4Var.C);
                gl.d3(new ql4(this, b2));
                float n = scaleGestureDetector.getFocusX() >= ((float) gl.q.x) / 2.0f ? (r0 - xn4Var.A) - xn4.n() : xn4.n();
                tua tuaVar = xn4Var.G;
                if (tuaVar.f) {
                    tuaVar.m.i = n;
                } else {
                    tuaVar.b = xn4Var.E;
                    tuaVar.c = true;
                    tuaVar.m.i = n;
                }
                tuaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = xn4Var.B;
                float e = xn4.e(focusY2 - (f3 / 2.0f), f3);
                tua tuaVar2 = xn4Var.H;
                if (tuaVar2.f) {
                    tuaVar2.m.i = e;
                } else {
                    tuaVar2.b = xn4Var.F;
                    tuaVar2.c = true;
                    tuaVar2.m.i = e;
                }
                tuaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                xn4 xn4Var = (xn4) this.b;
                WindowManager.LayoutParams layoutParams = xn4Var.f;
                xi8 xi8Var = xn4Var.b;
                if (xn4Var.u) {
                    xn4Var.u = false;
                    xn4Var.R = false;
                    xi8Var.Q();
                    gl.r(xn4Var.T);
                }
                xn4Var.v = true;
                layoutParams.width = (int) (xn4Var.i() * xn4Var.D);
                int R = xi8Var.R();
                int n0 = xi8Var.n0();
                float f = (R <= 0 || n0 <= 0) ? 0.5625f : n0 / R;
                layoutParams.height = (int) (((int) (xn4.j(f) * f)) * xn4Var.D);
                xn4Var.v();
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
                xn4 xn4Var = (xn4) this.b;
                tn4 b = tn4.b(xn4Var.d);
                b.a.edit().putFloat("scale_factor", xn4Var.C).apply();
                if (!xn4Var.G.f && !xn4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    rn4 rn4Var = new rn4(this, arrayList);
                    tua tuaVar = xn4Var.G;
                    if (tuaVar.f) {
                        tuaVar.a(rn4Var);
                    } else {
                        arrayList.add(tuaVar);
                    }
                    tua tuaVar2 = xn4Var.H;
                    if (!tuaVar2.f) {
                        arrayList.add(tuaVar2);
                        break;
                    } else {
                        tuaVar2.a(rn4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
