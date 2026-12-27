// default package

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class e83 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        lu4 lu4Var = (lu4) this.b;
        WindowManager.LayoutParams layoutParams = lu4Var.g;
        int i = (int) (lu4Var.i() * lu4Var.D);
        layoutParams.width = i;
        lu4Var.B = i;
        eu8 eu8Var = lu4Var.b;
        int R = eu8Var.R();
        int q0 = eu8Var.q0();
        float f = (R <= 0 || q0 <= 0) ? 0.5625f : q0 / R;
        int j = (int) (((int) (lu4.j(f) * f)) * lu4Var.D);
        layoutParams.height = j;
        lu4Var.C = j;
        lu4Var.v();
        lu4Var.a.b.d();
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
                t83 t83Var = ((f83) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = t83Var.a;
                ImageView imageView = t83Var.b;
                if (t83Var.J) {
                    return true;
                }
                float f = t83Var.P.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                t83Var.P.f(scaleFactor, t83Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), t83Var.P.a() * (jl4.y((imageView.getHeight() - t83Var.H) - (!t83Var.r ? an.m : 0), t83Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                t83Var.r(false);
                return true;
            default:
                lu4 lu4Var = (lu4) obj;
                lu4Var.D = lzg.a(scaleGestureDetector.getScaleFactor() * lu4Var.D, 0.75f, lu4Var.E);
                lu4Var.B = (int) (lu4Var.i() * lu4Var.D);
                eu8 eu8Var = lu4Var.b;
                int R = eu8Var.R();
                int q0 = eu8Var.q0();
                float f2 = (R <= 0 || q0 <= 0) ? 0.5625f : q0 / R;
                lu4Var.C = (int) (((int) (lu4.j(f2) * f2)) * lu4Var.D);
                an.h3(new ap4(this, (byte) 7));
                float n = scaleGestureDetector.getFocusX() >= ((float) an.q.x) / 2.0f ? (r0 - lu4Var.B) - lu4.n() : lu4.n();
                a8b a8bVar = lu4Var.H;
                if (a8bVar.f) {
                    a8bVar.m.i = n;
                } else {
                    a8bVar.b = lu4Var.F;
                    a8bVar.c = true;
                    a8bVar.m.i = n;
                }
                a8bVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = lu4Var.C;
                float e = lu4.e(focusY2 - (f3 / 2.0f), f3);
                a8b a8bVar2 = lu4Var.I;
                if (a8bVar2.f) {
                    a8bVar2.m.i = e;
                } else {
                    a8bVar2.b = lu4Var.G;
                    a8bVar2.c = true;
                    a8bVar2.m.i = e;
                }
                a8bVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                lu4 lu4Var = (lu4) this.b;
                WindowManager.LayoutParams layoutParams = lu4Var.g;
                eu8 eu8Var = lu4Var.b;
                if (lu4Var.v) {
                    lu4Var.v = false;
                    lu4Var.S = false;
                    eu8Var.P();
                    an.r(lu4Var.U);
                }
                lu4Var.w = true;
                layoutParams.width = (int) (lu4Var.i() * lu4Var.E);
                int R = eu8Var.R();
                int q0 = eu8Var.q0();
                float f = (R <= 0 || q0 <= 0) ? 0.5625f : q0 / R;
                layoutParams.height = (int) (((int) (lu4.j(f) * f)) * lu4Var.E);
                lu4Var.v();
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
                lu4 lu4Var = (lu4) this.b;
                iu4 c = iu4.c(lu4Var.d);
                c.a.edit().putFloat("scale_factor", lu4Var.D).apply();
                if (!lu4Var.H.f && !lu4Var.I.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    gu4 gu4Var = new gu4(this, arrayList);
                    a8b a8bVar = lu4Var.H;
                    if (a8bVar.f) {
                        a8bVar.a(gu4Var);
                    } else {
                        arrayList.add(a8bVar);
                    }
                    a8b a8bVar2 = lu4Var.I;
                    if (!a8bVar2.f) {
                        arrayList.add(a8bVar2);
                        break;
                    } else {
                        a8bVar2.a(gu4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
