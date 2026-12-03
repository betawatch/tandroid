// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class l53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        po4 po4Var = (po4) this.b;
        WindowManager.LayoutParams layoutParams = po4Var.f;
        int i = (int) (po4Var.i() * po4Var.C);
        layoutParams.width = i;
        po4Var.A = i;
        nj8 nj8Var = po4Var.b;
        int S = nj8Var.S();
        int o0 = nj8Var.o0();
        float f = (S <= 0 || o0 <= 0) ? 0.5625f : o0 / S;
        int j = (int) (((int) (po4.j(f) * f)) * po4Var.C);
        layoutParams.height = j;
        po4Var.B = j;
        po4Var.v();
        po4Var.a.b.d();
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
                a63 a63Var = ((m53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = a63Var.a;
                ImageView imageView = a63Var.b;
                if (a63Var.G) {
                    return true;
                }
                float f = a63Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                a63Var.M.f(scaleFactor, a63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), a63Var.M.a() * (ig4.x((imageView.getHeight() - a63Var.E) - (!a63Var.r ? ol.m : 0), a63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                a63Var.r(false);
                return true;
            default:
                po4 po4Var = (po4) obj;
                po4Var.C = yze.a(scaleGestureDetector.getScaleFactor() * po4Var.C, 0.75f, po4Var.D);
                po4Var.A = (int) (po4Var.i() * po4Var.C);
                nj8 nj8Var = po4Var.b;
                int S = nj8Var.S();
                int o0 = nj8Var.o0();
                float f2 = (S <= 0 || o0 <= 0) ? 0.5625f : o0 / S;
                po4Var.B = (int) (((int) (po4.j(f2) * f2)) * po4Var.C);
                ol.d3(new ul4(this, (byte) 3));
                float n = scaleGestureDetector.getFocusX() >= ((float) ol.q.x) / 2.0f ? (r0 - po4Var.A) - po4.n() : po4.n();
                mva mvaVar = po4Var.G;
                if (mvaVar.f) {
                    mvaVar.m.i = n;
                } else {
                    mvaVar.b = po4Var.E;
                    mvaVar.c = true;
                    mvaVar.m.i = n;
                }
                mvaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = po4Var.B;
                float e = po4.e(focusY2 - (f3 / 2.0f), f3);
                mva mvaVar2 = po4Var.H;
                if (mvaVar2.f) {
                    mvaVar2.m.i = e;
                } else {
                    mvaVar2.b = po4Var.F;
                    mvaVar2.c = true;
                    mvaVar2.m.i = e;
                }
                mvaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                po4 po4Var = (po4) this.b;
                WindowManager.LayoutParams layoutParams = po4Var.f;
                nj8 nj8Var = po4Var.b;
                if (po4Var.u) {
                    po4Var.u = false;
                    po4Var.R = false;
                    nj8Var.R();
                    ol.r(po4Var.T);
                }
                po4Var.v = true;
                layoutParams.width = (int) (po4Var.i() * po4Var.D);
                int S = nj8Var.S();
                int o0 = nj8Var.o0();
                float f = (S <= 0 || o0 <= 0) ? 0.5625f : o0 / S;
                layoutParams.height = (int) (((int) (po4.j(f) * f)) * po4Var.D);
                po4Var.v();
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
                po4 po4Var = (po4) this.b;
                zo3 F = zo3.F(po4Var.d);
                ((SharedPreferences) F.b).edit().putFloat("scale_factor", po4Var.C).apply();
                if (!po4Var.G.f && !po4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    ko4 ko4Var = new ko4(this, arrayList);
                    mva mvaVar = po4Var.G;
                    if (mvaVar.f) {
                        mvaVar.a(ko4Var);
                    } else {
                        arrayList.add(mvaVar);
                    }
                    mva mvaVar2 = po4Var.H;
                    if (!mvaVar2.f) {
                        arrayList.add(mvaVar2);
                        break;
                    } else {
                        mvaVar2.a(ko4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
