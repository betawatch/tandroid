// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class m53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        ro4 ro4Var = (ro4) this.b;
        WindowManager.LayoutParams layoutParams = ro4Var.f;
        int i = (int) (ro4Var.i() * ro4Var.C);
        layoutParams.width = i;
        ro4Var.A = i;
        oj8 oj8Var = ro4Var.b;
        int S = oj8Var.S();
        int o0 = oj8Var.o0();
        float f = (S <= 0 || o0 <= 0) ? 0.5625f : o0 / S;
        int j = (int) (((int) (ro4.j(f) * f)) * ro4Var.C);
        layoutParams.height = j;
        ro4Var.B = j;
        ro4Var.v();
        ro4Var.a.b.d();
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
                b63 b63Var = ((n53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = b63Var.a;
                ImageView imageView = b63Var.b;
                if (b63Var.G) {
                    return true;
                }
                float f = b63Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                b63Var.M.f(scaleFactor, b63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), b63Var.M.a() * (en4.w((imageView.getHeight() - b63Var.E) - (!b63Var.r ? pl.m : 0), b63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                b63Var.r(false);
                return true;
            default:
                ro4 ro4Var = (ro4) obj;
                ro4Var.C = yze.a(scaleGestureDetector.getScaleFactor() * ro4Var.C, 0.75f, ro4Var.D);
                ro4Var.A = (int) (ro4Var.i() * ro4Var.C);
                oj8 oj8Var = ro4Var.b;
                int S = oj8Var.S();
                int o0 = oj8Var.o0();
                float f2 = (S <= 0 || o0 <= 0) ? 0.5625f : o0 / S;
                ro4Var.B = (int) (((int) (ro4.j(f2) * f2)) * ro4Var.C);
                pl.e3(new vl4(this, (byte) 3));
                float n = scaleGestureDetector.getFocusX() >= ((float) pl.q.x) / 2.0f ? (r0 - ro4Var.A) - ro4.n() : ro4.n();
                nva nvaVar = ro4Var.G;
                if (nvaVar.f) {
                    nvaVar.m.i = n;
                } else {
                    nvaVar.b = ro4Var.E;
                    nvaVar.c = true;
                    nvaVar.m.i = n;
                }
                nvaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = ro4Var.B;
                float e = ro4.e(focusY2 - (f3 / 2.0f), f3);
                nva nvaVar2 = ro4Var.H;
                if (nvaVar2.f) {
                    nvaVar2.m.i = e;
                } else {
                    nvaVar2.b = ro4Var.F;
                    nvaVar2.c = true;
                    nvaVar2.m.i = e;
                }
                nvaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                ro4 ro4Var = (ro4) this.b;
                WindowManager.LayoutParams layoutParams = ro4Var.f;
                oj8 oj8Var = ro4Var.b;
                if (ro4Var.u) {
                    ro4Var.u = false;
                    ro4Var.R = false;
                    oj8Var.R();
                    pl.r(ro4Var.T);
                }
                ro4Var.v = true;
                layoutParams.width = (int) (ro4Var.i() * ro4Var.D);
                int S = oj8Var.S();
                int o0 = oj8Var.o0();
                float f = (S <= 0 || o0 <= 0) ? 0.5625f : o0 / S;
                layoutParams.height = (int) (((int) (ro4.j(f) * f)) * ro4Var.D);
                ro4Var.v();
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
                ro4 ro4Var = (ro4) this.b;
                ap3 F = ap3.F(ro4Var.d);
                ((SharedPreferences) F.b).edit().putFloat("scale_factor", ro4Var.C).apply();
                if (!ro4Var.G.f && !ro4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    mo4 mo4Var = new mo4(this, arrayList);
                    nva nvaVar = ro4Var.G;
                    if (nvaVar.f) {
                        nvaVar.a(mo4Var);
                    } else {
                        arrayList.add(nvaVar);
                    }
                    nva nvaVar2 = ro4Var.H;
                    if (!nvaVar2.f) {
                        arrayList.add(nvaVar2);
                        break;
                    } else {
                        nvaVar2.a(mo4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
