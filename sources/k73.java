// default package

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class k73 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        nt4 nt4Var = (nt4) this.b;
        WindowManager.LayoutParams layoutParams = nt4Var.g;
        int i = (int) (nt4Var.i() * nt4Var.D);
        layoutParams.width = i;
        nt4Var.B = i;
        wt8 wt8Var = nt4Var.b;
        int V = wt8Var.V();
        int i0 = wt8Var.i0();
        float f = (V <= 0 || i0 <= 0) ? 0.5625f : i0 / V;
        int j = (int) (((int) (nt4.j(f) * f)) * nt4Var.D);
        layoutParams.height = j;
        nt4Var.C = j;
        nt4Var.v();
        nt4Var.a.b.d();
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
                z73 z73Var = ((l73) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = z73Var.a;
                ImageView imageView = z73Var.b;
                if (z73Var.J) {
                    return true;
                }
                float f = z73Var.P.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                z73Var.P.f(scaleFactor, z73Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), z73Var.P.a() * (nk4.y((imageView.getHeight() - z73Var.H) - (!z73Var.r ? cm.m : 0), z73Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                z73Var.r(false);
                return true;
            default:
                nt4 nt4Var = (nt4) obj;
                nt4Var.D = dff.a(scaleGestureDetector.getScaleFactor() * nt4Var.D, 0.75f, nt4Var.E);
                nt4Var.B = (int) (nt4Var.i() * nt4Var.D);
                wt8 wt8Var = nt4Var.b;
                int V = wt8Var.V();
                int i0 = wt8Var.i0();
                float f2 = (V <= 0 || i0 <= 0) ? 0.5625f : i0 / V;
                nt4Var.C = (int) (((int) (nt4.j(f2) * f2)) * nt4Var.D);
                cm.f3(new cp4(this, (byte) 4));
                float n = scaleGestureDetector.getFocusX() >= ((float) cm.q.x) / 2.0f ? (r0 - nt4Var.B) - nt4.n() : nt4.n();
                j7b j7bVar = nt4Var.H;
                if (j7bVar.f) {
                    j7bVar.m.i = n;
                } else {
                    j7bVar.b = nt4Var.F;
                    j7bVar.c = true;
                    j7bVar.m.i = n;
                }
                j7bVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = nt4Var.C;
                float e = nt4.e(focusY2 - (f3 / 2.0f), f3);
                j7b j7bVar2 = nt4Var.I;
                if (j7bVar2.f) {
                    j7bVar2.m.i = e;
                } else {
                    j7bVar2.b = nt4Var.G;
                    j7bVar2.c = true;
                    j7bVar2.m.i = e;
                }
                j7bVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                nt4 nt4Var = (nt4) this.b;
                WindowManager.LayoutParams layoutParams = nt4Var.g;
                wt8 wt8Var = nt4Var.b;
                if (nt4Var.v) {
                    nt4Var.v = false;
                    nt4Var.S = false;
                    wt8Var.T();
                    cm.r(nt4Var.U);
                }
                nt4Var.w = true;
                layoutParams.width = (int) (nt4Var.i() * nt4Var.E);
                int V = wt8Var.V();
                int i0 = wt8Var.i0();
                float f = (V <= 0 || i0 <= 0) ? 0.5625f : i0 / V;
                layoutParams.height = (int) (((int) (nt4.j(f) * f)) * nt4Var.E);
                nt4Var.v();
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
                nt4 nt4Var = (nt4) this.b;
                kt4 b = kt4.b(nt4Var.d);
                b.a.edit().putFloat("scale_factor", nt4Var.D).apply();
                if (!nt4Var.H.f && !nt4Var.I.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    it4 it4Var = new it4(this, arrayList);
                    j7b j7bVar = nt4Var.H;
                    if (j7bVar.f) {
                        j7bVar.a(it4Var);
                    } else {
                        arrayList.add(j7bVar);
                    }
                    j7b j7bVar2 = nt4Var.I;
                    if (!j7bVar2.f) {
                        arrayList.add(j7bVar2);
                        break;
                    } else {
                        j7bVar2.a(it4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
