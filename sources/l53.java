// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class l53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        qo4 qo4Var = (qo4) this.b;
        WindowManager.LayoutParams layoutParams = qo4Var.f;
        int i = (int) (qo4Var.i() * qo4Var.C);
        layoutParams.width = i;
        qo4Var.A = i;
        oj8 oj8Var = qo4Var.b;
        int S = oj8Var.S();
        int o0 = oj8Var.o0();
        float f = (S <= 0 || o0 <= 0) ? 0.5625f : o0 / S;
        int j = (int) (((int) (qo4.j(f) * f)) * qo4Var.C);
        layoutParams.height = j;
        qo4Var.B = j;
        qo4Var.v();
        qo4Var.a.b.d();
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
                a63Var.M.f(scaleFactor, a63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), a63Var.M.a() * (jg4.x((imageView.getHeight() - a63Var.E) - (!a63Var.r ? ol.m : 0), a63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                a63Var.r(false);
                return true;
            default:
                qo4 qo4Var = (qo4) obj;
                qo4Var.C = zze.a(scaleGestureDetector.getScaleFactor() * qo4Var.C, 0.75f, qo4Var.D);
                qo4Var.A = (int) (qo4Var.i() * qo4Var.C);
                oj8 oj8Var = qo4Var.b;
                int S = oj8Var.S();
                int o0 = oj8Var.o0();
                float f2 = (S <= 0 || o0 <= 0) ? 0.5625f : o0 / S;
                qo4Var.B = (int) (((int) (qo4.j(f2) * f2)) * qo4Var.C);
                ol.d3(new vl4(this, (byte) 3));
                float n = scaleGestureDetector.getFocusX() >= ((float) ol.q.x) / 2.0f ? (r0 - qo4Var.A) - qo4.n() : qo4.n();
                nva nvaVar = qo4Var.G;
                if (nvaVar.f) {
                    nvaVar.m.i = n;
                } else {
                    nvaVar.b = qo4Var.E;
                    nvaVar.c = true;
                    nvaVar.m.i = n;
                }
                nvaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = qo4Var.B;
                float e = qo4.e(focusY2 - (f3 / 2.0f), f3);
                nva nvaVar2 = qo4Var.H;
                if (nvaVar2.f) {
                    nvaVar2.m.i = e;
                } else {
                    nvaVar2.b = qo4Var.F;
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
                qo4 qo4Var = (qo4) this.b;
                WindowManager.LayoutParams layoutParams = qo4Var.f;
                oj8 oj8Var = qo4Var.b;
                if (qo4Var.u) {
                    qo4Var.u = false;
                    qo4Var.R = false;
                    oj8Var.R();
                    ol.r(qo4Var.T);
                }
                qo4Var.v = true;
                layoutParams.width = (int) (qo4Var.i() * qo4Var.D);
                int S = oj8Var.S();
                int o0 = oj8Var.o0();
                float f = (S <= 0 || o0 <= 0) ? 0.5625f : o0 / S;
                layoutParams.height = (int) (((int) (qo4.j(f) * f)) * qo4Var.D);
                qo4Var.v();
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
                qo4 qo4Var = (qo4) this.b;
                zo3 F = zo3.F(qo4Var.d);
                ((SharedPreferences) F.b).edit().putFloat("scale_factor", qo4Var.C).apply();
                if (!qo4Var.G.f && !qo4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    lo4 lo4Var = new lo4(this, arrayList);
                    nva nvaVar = qo4Var.G;
                    if (nvaVar.f) {
                        nvaVar.a(lo4Var);
                    } else {
                        arrayList.add(nvaVar);
                    }
                    nva nvaVar2 = qo4Var.H;
                    if (!nvaVar2.f) {
                        arrayList.add(nvaVar2);
                        break;
                    } else {
                        nvaVar2.a(lo4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
