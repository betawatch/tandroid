// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class v33 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        um4 um4Var = (um4) this.b;
        WindowManager.LayoutParams layoutParams = um4Var.f;
        int i = (int) (um4Var.i() * um4Var.C);
        layoutParams.width = i;
        um4Var.A = i;
        lg8 lg8Var = um4Var.b;
        int U = lg8Var.U();
        int q0 = lg8Var.q0();
        float f = (U <= 0 || q0 <= 0) ? 0.5625f : q0 / U;
        int j = (int) (((int) (um4.j(f) * f)) * um4Var.C);
        layoutParams.height = j;
        um4Var.B = j;
        um4Var.v();
        um4Var.a.b.d();
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        byte b = this.a;
        Object obj = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                k43 k43Var = ((w33) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = k43Var.a;
                ImageView imageView = k43Var.b;
                if (k43Var.G) {
                    return true;
                }
                float f = k43Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                k43Var.M.f(scaleFactor, k43Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), k43Var.M.a() * (me4.x((imageView.getHeight() - k43Var.E) - (!k43Var.r ? gl.m : 0), k43Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                k43Var.r(false);
                return true;
            default:
                um4 um4Var = (um4) obj;
                um4Var.C = bwe.a(scaleGestureDetector.getScaleFactor() * um4Var.C, 0.75f, um4Var.D);
                um4Var.A = (int) (um4Var.i() * um4Var.C);
                lg8 lg8Var = um4Var.b;
                int U = lg8Var.U();
                int q0 = lg8Var.q0();
                float f2 = (U <= 0 || q0 <= 0) ? 0.5625f : q0 / U;
                um4Var.B = (int) (((int) (um4.j(f2) * f2)) * um4Var.C);
                gl.d3(new lm4(this, b2));
                float n = scaleGestureDetector.getFocusX() >= ((float) gl.q.x) / 2.0f ? (r0 - um4Var.A) - um4.n() : um4.n();
                hsa hsaVar = um4Var.G;
                if (hsaVar.f) {
                    hsaVar.m.i = n;
                } else {
                    hsaVar.b = um4Var.E;
                    hsaVar.c = true;
                    hsaVar.m.i = n;
                }
                hsaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = um4Var.B;
                float e = um4.e(focusY2 - (f3 / 2.0f), f3);
                hsa hsaVar2 = um4Var.H;
                if (hsaVar2.f) {
                    hsaVar2.m.i = e;
                } else {
                    hsaVar2.b = um4Var.F;
                    hsaVar2.c = true;
                    hsaVar2.m.i = e;
                }
                hsaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                um4 um4Var = (um4) this.b;
                WindowManager.LayoutParams layoutParams = um4Var.f;
                lg8 lg8Var = um4Var.b;
                if (um4Var.u) {
                    um4Var.u = false;
                    um4Var.R = false;
                    lg8Var.T();
                    gl.r(um4Var.T);
                }
                um4Var.v = true;
                layoutParams.width = (int) (um4Var.i() * um4Var.D);
                int U = lg8Var.U();
                int q0 = lg8Var.q0();
                float f = (U <= 0 || q0 <= 0) ? 0.5625f : q0 / U;
                layoutParams.height = (int) (((int) (um4.j(f) * f)) * um4Var.D);
                um4Var.v();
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
                um4 um4Var = (um4) this.b;
                hk4 Q = hk4.Q(um4Var.d);
                ((SharedPreferences) Q.b).edit().putFloat("scale_factor", um4Var.C).apply();
                if (!um4Var.G.f && !um4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    pm4 pm4Var = new pm4(this, arrayList);
                    hsa hsaVar = um4Var.G;
                    if (hsaVar.f) {
                        hsaVar.a(pm4Var);
                    } else {
                        arrayList.add(hsaVar);
                    }
                    hsa hsaVar2 = um4Var.H;
                    if (!hsaVar2.f) {
                        arrayList.add(hsaVar2);
                        break;
                    } else {
                        hsaVar2.a(pm4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
