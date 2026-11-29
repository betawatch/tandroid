// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class t43 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        an4 an4Var = (an4) this.b;
        WindowManager.LayoutParams layoutParams = an4Var.f;
        int i = (int) (an4Var.i() * an4Var.C);
        layoutParams.width = i;
        an4Var.A = i;
        ug8 ug8Var = an4Var.b;
        int T = ug8Var.T();
        int o0 = ug8Var.o0();
        float f = (T <= 0 || o0 <= 0) ? 0.5625f : o0 / T;
        int j = (int) (((int) (an4.j(f) * f)) * an4Var.C);
        layoutParams.height = j;
        an4Var.B = j;
        an4Var.v();
        an4Var.a.b.d();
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
                i53 i53Var = ((u43) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = i53Var.a;
                ImageView imageView = i53Var.b;
                if (i53Var.G) {
                    return true;
                }
                float f = i53Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                i53Var.M.f(scaleFactor, i53Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), i53Var.M.a() * (te4.x((imageView.getHeight() - i53Var.E) - (!i53Var.r ? hm.m : 0), i53Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                i53Var.r(false);
                return true;
            default:
                an4 an4Var = (an4) obj;
                an4Var.C = owe.a(scaleGestureDetector.getScaleFactor() * an4Var.C, 0.75f, an4Var.D);
                an4Var.A = (int) (an4Var.i() * an4Var.C);
                ug8 ug8Var = an4Var.b;
                int T = ug8Var.T();
                int o0 = ug8Var.o0();
                float f2 = (T <= 0 || o0 <= 0) ? 0.5625f : o0 / T;
                an4Var.B = (int) (((int) (an4.j(f2) * f2)) * an4Var.C);
                hm.c3(new qi4(this, (byte) 4));
                float n = scaleGestureDetector.getFocusX() >= ((float) hm.q.x) / 2.0f ? (r0 - an4Var.A) - an4.n() : an4.n();
                qsa qsaVar = an4Var.G;
                if (qsaVar.f) {
                    qsaVar.m.i = n;
                } else {
                    qsaVar.b = an4Var.E;
                    qsaVar.c = true;
                    qsaVar.m.i = n;
                }
                qsaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = an4Var.B;
                float e = an4.e(focusY2 - (f3 / 2.0f), f3);
                qsa qsaVar2 = an4Var.H;
                if (qsaVar2.f) {
                    qsaVar2.m.i = e;
                } else {
                    qsaVar2.b = an4Var.F;
                    qsaVar2.c = true;
                    qsaVar2.m.i = e;
                }
                qsaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                an4 an4Var = (an4) this.b;
                WindowManager.LayoutParams layoutParams = an4Var.f;
                ug8 ug8Var = an4Var.b;
                if (an4Var.u) {
                    an4Var.u = false;
                    an4Var.R = false;
                    ug8Var.S();
                    hm.r(an4Var.T);
                }
                an4Var.v = true;
                layoutParams.width = (int) (an4Var.i() * an4Var.D);
                int T = ug8Var.T();
                int o0 = ug8Var.o0();
                float f = (T <= 0 || o0 <= 0) ? 0.5625f : o0 / T;
                layoutParams.height = (int) (((int) (an4.j(f) * f)) * an4Var.D);
                an4Var.v();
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
                an4 an4Var = (an4) this.b;
                ci4 K = ci4.K(an4Var.d);
                ((SharedPreferences) K.b).edit().putFloat("scale_factor", an4Var.C).apply();
                if (!an4Var.G.f && !an4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    wm4 wm4Var = new wm4(this, arrayList);
                    qsa qsaVar = an4Var.G;
                    if (qsaVar.f) {
                        qsaVar.a(wm4Var);
                    } else {
                        arrayList.add(qsaVar);
                    }
                    qsa qsaVar2 = an4Var.H;
                    if (!qsaVar2.f) {
                        arrayList.add(qsaVar2);
                        break;
                    } else {
                        qsaVar2.a(wm4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
