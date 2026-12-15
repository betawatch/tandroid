// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class h63 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        up4 up4Var = (up4) this.b;
        WindowManager.LayoutParams layoutParams = up4Var.f;
        int i = (int) (up4Var.i() * up4Var.C);
        layoutParams.width = i;
        up4Var.A = i;
        gn8 gn8Var = up4Var.b;
        int U0 = gn8Var.U0();
        int R1 = gn8Var.R1();
        float f = (U0 <= 0 || R1 <= 0) ? 0.5625f : R1 / U0;
        int j = (int) (((int) (up4.j(f) * f)) * up4Var.C);
        layoutParams.height = j;
        up4Var.B = j;
        up4Var.v();
        up4Var.a.b.d();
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
                w63Var.M.f(scaleFactor, w63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), w63Var.M.a() * (jo4.w((imageView.getHeight() - w63Var.E) - (!w63Var.r ? bm.m : 0), w63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                w63Var.r(false);
                return true;
            default:
                up4 up4Var = (up4) obj;
                up4Var.C = q4f.a(scaleGestureDetector.getScaleFactor() * up4Var.C, 0.75f, up4Var.D);
                up4Var.A = (int) (up4Var.i() * up4Var.C);
                gn8 gn8Var = up4Var.b;
                int U0 = gn8Var.U0();
                int R1 = gn8Var.R1();
                float f2 = (U0 <= 0 || R1 <= 0) ? 0.5625f : R1 / U0;
                up4Var.B = (int) (((int) (up4.j(f2) * f2)) * up4Var.C);
                bm.f3(new ll4(this, (byte) 4));
                float n = scaleGestureDetector.getFocusX() >= ((float) bm.q.x) / 2.0f ? (r0 - up4Var.A) - up4.n() : up4.n();
                pza pzaVar = up4Var.G;
                if (pzaVar.f) {
                    pzaVar.m.i = n;
                } else {
                    pzaVar.b = up4Var.E;
                    pzaVar.c = true;
                    pzaVar.m.i = n;
                }
                pzaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = up4Var.B;
                float e = up4.e(focusY2 - (f3 / 2.0f), f3);
                pza pzaVar2 = up4Var.H;
                if (pzaVar2.f) {
                    pzaVar2.m.i = e;
                } else {
                    pzaVar2.b = up4Var.F;
                    pzaVar2.c = true;
                    pzaVar2.m.i = e;
                }
                pzaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                up4 up4Var = (up4) this.b;
                WindowManager.LayoutParams layoutParams = up4Var.f;
                gn8 gn8Var = up4Var.b;
                if (up4Var.u) {
                    up4Var.u = false;
                    up4Var.R = false;
                    gn8Var.P0();
                    bm.r(up4Var.T);
                }
                up4Var.v = true;
                layoutParams.width = (int) (up4Var.i() * up4Var.D);
                int U0 = gn8Var.U0();
                int R1 = gn8Var.R1();
                float f = (U0 <= 0 || R1 <= 0) ? 0.5625f : R1 / U0;
                layoutParams.height = (int) (((int) (up4.j(f) * f)) * up4Var.D);
                up4Var.v();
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
                up4 up4Var = (up4) this.b;
                pd3 z = pd3.z(up4Var.d);
                ((SharedPreferences) z.b).edit().putFloat("scale_factor", up4Var.C).apply();
                if (!up4Var.G.f && !up4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    qp4 qp4Var = new qp4(this, arrayList);
                    pza pzaVar = up4Var.G;
                    if (pzaVar.f) {
                        pzaVar.a(qp4Var);
                    } else {
                        arrayList.add(pzaVar);
                    }
                    pza pzaVar2 = up4Var.H;
                    if (!pzaVar2.f) {
                        arrayList.add(pzaVar2);
                        break;
                    } else {
                        pzaVar2.a(qp4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
