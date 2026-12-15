// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class h63 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        tp4 tp4Var = (tp4) this.b;
        WindowManager.LayoutParams layoutParams = tp4Var.f;
        int i = (int) (tp4Var.i() * tp4Var.C);
        layoutParams.width = i;
        tp4Var.A = i;
        dn8 dn8Var = tp4Var.b;
        int U0 = dn8Var.U0();
        int R1 = dn8Var.R1();
        float f = (U0 <= 0 || R1 <= 0) ? 0.5625f : R1 / U0;
        int j = (int) (((int) (tp4.j(f) * f)) * tp4Var.C);
        layoutParams.height = j;
        tp4Var.B = j;
        tp4Var.v();
        tp4Var.a.b.d();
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
                w63 w63Var = ((i63) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = w63Var.a;
                ImageView imageView = w63Var.b;
                if (w63Var.G) {
                    return true;
                }
                float f = w63Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                w63Var.M.f(scaleFactor, w63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), w63Var.M.a() * (io4.w((imageView.getHeight() - w63Var.E) - (!w63Var.r ? bm.m : 0), w63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                w63Var.r(false);
                return true;
            default:
                tp4 tp4Var = (tp4) obj;
                tp4Var.C = m4f.a(scaleGestureDetector.getScaleFactor() * tp4Var.C, 0.75f, tp4Var.D);
                tp4Var.A = (int) (tp4Var.i() * tp4Var.C);
                dn8 dn8Var = tp4Var.b;
                int U0 = dn8Var.U0();
                int R1 = dn8Var.R1();
                float f2 = (U0 <= 0 || R1 <= 0) ? 0.5625f : R1 / U0;
                tp4Var.B = (int) (((int) (tp4.j(f2) * f2)) * tp4Var.C);
                bm.f3(new kl4(this, (byte) 4));
                float n = scaleGestureDetector.getFocusX() >= ((float) bm.q.x) / 2.0f ? (r0 - tp4Var.A) - tp4.n() : tp4.n();
                mza mzaVar = tp4Var.G;
                if (mzaVar.f) {
                    mzaVar.m.i = n;
                } else {
                    mzaVar.b = tp4Var.E;
                    mzaVar.c = true;
                    mzaVar.m.i = n;
                }
                mzaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = tp4Var.B;
                float e = tp4.e(focusY2 - (f3 / 2.0f), f3);
                mza mzaVar2 = tp4Var.H;
                if (mzaVar2.f) {
                    mzaVar2.m.i = e;
                } else {
                    mzaVar2.b = tp4Var.F;
                    mzaVar2.c = true;
                    mzaVar2.m.i = e;
                }
                mzaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                tp4 tp4Var = (tp4) this.b;
                WindowManager.LayoutParams layoutParams = tp4Var.f;
                dn8 dn8Var = tp4Var.b;
                if (tp4Var.u) {
                    tp4Var.u = false;
                    tp4Var.R = false;
                    dn8Var.P0();
                    bm.r(tp4Var.T);
                }
                tp4Var.v = true;
                layoutParams.width = (int) (tp4Var.i() * tp4Var.D);
                int U0 = dn8Var.U0();
                int R1 = dn8Var.R1();
                float f = (U0 <= 0 || R1 <= 0) ? 0.5625f : R1 / U0;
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
                pd3 z = pd3.z(tp4Var.d);
                ((SharedPreferences) z.b).edit().putFloat("scale_factor", tp4Var.C).apply();
                if (!tp4Var.G.f && !tp4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    pp4 pp4Var = new pp4(this, arrayList);
                    mza mzaVar = tp4Var.G;
                    if (mzaVar.f) {
                        mzaVar.a(pp4Var);
                    } else {
                        arrayList.add(mzaVar);
                    }
                    mza mzaVar2 = tp4Var.H;
                    if (!mzaVar2.f) {
                        arrayList.add(mzaVar2);
                        break;
                    } else {
                        mzaVar2.a(pp4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
