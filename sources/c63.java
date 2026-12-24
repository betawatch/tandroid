// default package

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c63 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        tp4 tp4Var = (tp4) this.b;
        WindowManager.LayoutParams layoutParams = tp4Var.f;
        int i = (int) (tp4Var.i() * tp4Var.C);
        layoutParams.width = i;
        tp4Var.A = i;
        wo8 wo8Var = tp4Var.b;
        int X = wo8Var.X();
        int n0 = wo8Var.n0();
        float f = (X <= 0 || n0 <= 0) ? 0.5625f : n0 / X;
        int j = (int) (((int) (tp4.j(f) * f)) * tp4Var.C);
        layoutParams.height = j;
        tp4Var.B = j;
        tp4Var.v();
        tp4Var.a.b.d();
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
                r63 r63Var = ((d63) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = r63Var.a;
                ImageView imageView = r63Var.b;
                if (r63Var.G) {
                    return true;
                }
                float f = r63Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                r63Var.M.f(scaleFactor, r63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), r63Var.M.a() * (ho4.y((imageView.getHeight() - r63Var.E) - (!r63Var.r ? bm.m : 0), r63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                r63Var.r(false);
                return true;
            default:
                tp4 tp4Var = (tp4) obj;
                tp4Var.C = u7f.a(scaleGestureDetector.getScaleFactor() * tp4Var.C, 0.75f, tp4Var.D);
                tp4Var.A = (int) (tp4Var.i() * tp4Var.C);
                wo8 wo8Var = tp4Var.b;
                int X = wo8Var.X();
                int n0 = wo8Var.n0();
                float f2 = (X <= 0 || n0 <= 0) ? 0.5625f : n0 / X;
                tp4Var.B = (int) (((int) (tp4.j(f2) * f2)) * tp4Var.C);
                bm.g3(new mn4(this, b2));
                float n = scaleGestureDetector.getFocusX() >= ((float) bm.q.x) / 2.0f ? (r0 - tp4Var.A) - tp4.n() : tp4.n();
                l1b l1bVar = tp4Var.G;
                if (l1bVar.f) {
                    l1bVar.m.i = n;
                } else {
                    l1bVar.b = tp4Var.E;
                    l1bVar.c = true;
                    l1bVar.m.i = n;
                }
                l1bVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = tp4Var.B;
                float e = tp4.e(focusY2 - (f3 / 2.0f), f3);
                l1b l1bVar2 = tp4Var.H;
                if (l1bVar2.f) {
                    l1bVar2.m.i = e;
                } else {
                    l1bVar2.b = tp4Var.F;
                    l1bVar2.c = true;
                    l1bVar2.m.i = e;
                }
                l1bVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                tp4 tp4Var = (tp4) this.b;
                WindowManager.LayoutParams layoutParams = tp4Var.f;
                wo8 wo8Var = tp4Var.b;
                if (tp4Var.u) {
                    tp4Var.u = false;
                    tp4Var.R = false;
                    wo8Var.V();
                    bm.r(tp4Var.T);
                }
                tp4Var.v = true;
                layoutParams.width = (int) (tp4Var.i() * tp4Var.D);
                int X = wo8Var.X();
                int n0 = wo8Var.n0();
                float f = (X <= 0 || n0 <= 0) ? 0.5625f : n0 / X;
                layoutParams.height = (int) (((int) (tp4.j(f) * f)) * tp4Var.D);
                tp4Var.v();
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
                tp4 tp4Var = (tp4) this.b;
                qp4 b = qp4.b(tp4Var.d);
                b.a.edit().putFloat("scale_factor", tp4Var.C).apply();
                if (!tp4Var.G.f && !tp4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    op4 op4Var = new op4(this, arrayList);
                    l1b l1bVar = tp4Var.G;
                    if (l1bVar.f) {
                        l1bVar.a(op4Var);
                    } else {
                        arrayList.add(l1bVar);
                    }
                    l1b l1bVar2 = tp4Var.H;
                    if (!l1bVar2.f) {
                        arrayList.add(l1bVar2);
                        break;
                    } else {
                        l1bVar2.a(op4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
