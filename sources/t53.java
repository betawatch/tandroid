// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class t53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        ep4 ep4Var = (ep4) this.b;
        WindowManager.LayoutParams layoutParams = ep4Var.f;
        int i = (int) (ep4Var.i() * ep4Var.C);
        layoutParams.width = i;
        ep4Var.A = i;
        am8 am8Var = ep4Var.b;
        int X = am8Var.X();
        int v0 = am8Var.v0();
        float f = (X <= 0 || v0 <= 0) ? 0.5625f : v0 / X;
        int j = (int) (((int) (ep4.j(f) * f)) * ep4Var.C);
        layoutParams.height = j;
        ep4Var.B = j;
        ep4Var.v();
        ep4Var.a.b.d();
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
                i63 i63Var = ((u53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = i63Var.a;
                ImageView imageView = i63Var.b;
                if (i63Var.G) {
                    return true;
                }
                float f = i63Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                i63Var.M.f(scaleFactor, i63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), i63Var.M.a() * (ah4.x((imageView.getHeight() - i63Var.E) - (!i63Var.r ? am.m : 0), i63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                i63Var.r(false);
                return true;
            default:
                ep4 ep4Var = (ep4) obj;
                ep4Var.C = i2f.a(scaleGestureDetector.getScaleFactor() * ep4Var.C, 0.75f, ep4Var.D);
                ep4Var.A = (int) (ep4Var.i() * ep4Var.C);
                am8 am8Var = ep4Var.b;
                int X = am8Var.X();
                int v0 = am8Var.v0();
                float f2 = (X <= 0 || v0 <= 0) ? 0.5625f : v0 / X;
                ep4Var.B = (int) (((int) (ep4.j(f2) * f2)) * ep4Var.C);
                am.f3(new wk4(this, (byte) 4));
                float n = scaleGestureDetector.getFocusX() >= ((float) am.q.x) / 2.0f ? (r0 - ep4Var.A) - ep4.n() : ep4.n();
                zxa zxaVar = ep4Var.G;
                if (zxaVar.f) {
                    zxaVar.m.i = n;
                } else {
                    zxaVar.b = ep4Var.E;
                    zxaVar.c = true;
                    zxaVar.m.i = n;
                }
                zxaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = ep4Var.B;
                float e = ep4.e(focusY2 - (f3 / 2.0f), f3);
                zxa zxaVar2 = ep4Var.H;
                if (zxaVar2.f) {
                    zxaVar2.m.i = e;
                } else {
                    zxaVar2.b = ep4Var.F;
                    zxaVar2.c = true;
                    zxaVar2.m.i = e;
                }
                zxaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                ep4 ep4Var = (ep4) this.b;
                WindowManager.LayoutParams layoutParams = ep4Var.f;
                am8 am8Var = ep4Var.b;
                if (ep4Var.u) {
                    ep4Var.u = false;
                    ep4Var.R = false;
                    am8Var.W();
                    am.r(ep4Var.T);
                }
                ep4Var.v = true;
                layoutParams.width = (int) (ep4Var.i() * ep4Var.D);
                int X = am8Var.X();
                int v0 = am8Var.v0();
                float f = (X <= 0 || v0 <= 0) ? 0.5625f : v0 / X;
                layoutParams.height = (int) (((int) (ep4.j(f) * f)) * ep4Var.D);
                ep4Var.v();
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
                ep4 ep4Var = (ep4) this.b;
                w64 J = w64.J(ep4Var.d);
                ((SharedPreferences) J.b).edit().putFloat("scale_factor", ep4Var.C).apply();
                if (!ep4Var.G.f && !ep4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    zo4 zo4Var = new zo4(this, arrayList);
                    zxa zxaVar = ep4Var.G;
                    if (zxaVar.f) {
                        zxaVar.a(zo4Var);
                    } else {
                        arrayList.add(zxaVar);
                    }
                    zxa zxaVar2 = ep4Var.H;
                    if (!zxaVar2.f) {
                        arrayList.add(zxaVar2);
                        break;
                    } else {
                        zxaVar2.a(zo4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
