// default package

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        pq4 pq4Var = (pq4) this.b;
        WindowManager.LayoutParams layoutParams = pq4Var.g;
        int i = (int) (pq4Var.i() * pq4Var.D);
        layoutParams.width = i;
        pq4Var.B = i;
        mo8 mo8Var = pq4Var.b;
        int L = mo8Var.L();
        int a0 = mo8Var.a0();
        float f = (L <= 0 || a0 <= 0) ? 0.5625f : a0 / L;
        int j = (int) (((int) (pq4.j(f) * f)) * pq4Var.D);
        layoutParams.height = j;
        pq4Var.C = j;
        pq4Var.v();
        pq4Var.a.b.d();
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
                z53 z53Var = ((l53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = z53Var.a;
                ImageView imageView = z53Var.b;
                if (z53Var.J) {
                    return true;
                }
                float f = z53Var.P.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                z53Var.P.f(scaleFactor, z53Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), z53Var.P.a() * (sh4.y((imageView.getHeight() - z53Var.H) - (!z53Var.r ? nm.m : 0), z53Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                z53Var.r(false);
                return true;
            default:
                pq4 pq4Var = (pq4) obj;
                pq4Var.D = mvh.a(scaleGestureDetector.getScaleFactor() * pq4Var.D, 0.75f, pq4Var.E);
                pq4Var.B = (int) (pq4Var.i() * pq4Var.D);
                mo8 mo8Var = pq4Var.b;
                int L = mo8Var.L();
                int a0 = mo8Var.a0();
                float f2 = (L <= 0 || a0 <= 0) ? 0.5625f : a0 / L;
                pq4Var.C = (int) (((int) (pq4.j(f2) * f2)) * pq4Var.D);
                nm.h3(new al4(this, (byte) 9));
                float n = scaleGestureDetector.getFocusX() >= ((float) nm.q.x) / 2.0f ? (r0 - pq4Var.B) - pq4.n() : pq4.n();
                sza szaVar = pq4Var.H;
                if (szaVar.f) {
                    szaVar.m.i = n;
                } else {
                    szaVar.b = pq4Var.F;
                    szaVar.c = true;
                    szaVar.m.i = n;
                }
                szaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = pq4Var.C;
                float e = pq4.e(focusY2 - (f3 / 2.0f), f3);
                sza szaVar2 = pq4Var.I;
                if (szaVar2.f) {
                    szaVar2.m.i = e;
                } else {
                    szaVar2.b = pq4Var.G;
                    szaVar2.c = true;
                    szaVar2.m.i = e;
                }
                szaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                pq4 pq4Var = (pq4) this.b;
                WindowManager.LayoutParams layoutParams = pq4Var.g;
                mo8 mo8Var = pq4Var.b;
                if (pq4Var.v) {
                    pq4Var.v = false;
                    pq4Var.S = false;
                    mo8Var.K();
                    nm.r(pq4Var.U);
                }
                pq4Var.w = true;
                layoutParams.width = (int) (pq4Var.i() * pq4Var.E);
                int L = mo8Var.L();
                int a0 = mo8Var.a0();
                float f = (L <= 0 || a0 <= 0) ? 0.5625f : a0 / L;
                layoutParams.height = (int) (((int) (pq4.j(f) * f)) * pq4Var.E);
                pq4Var.v();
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
                pq4 pq4Var = (pq4) this.b;
                mq4 c = mq4.c(pq4Var.d);
                c.a.edit().putFloat("scale_factor", pq4Var.D).apply();
                if (!pq4Var.H.f && !pq4Var.I.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    kq4 kq4Var = new kq4(this, arrayList);
                    sza szaVar = pq4Var.H;
                    if (szaVar.f) {
                        szaVar.a(kq4Var);
                    } else {
                        arrayList.add(szaVar);
                    }
                    sza szaVar2 = pq4Var.I;
                    if (!szaVar2.f) {
                        arrayList.add(szaVar2);
                        break;
                    } else {
                        szaVar2.a(kq4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
