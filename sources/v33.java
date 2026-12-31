// default package

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v33 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        do4 do4Var = (do4) this.b;
        WindowManager.LayoutParams layoutParams = do4Var.g;
        int i = (int) (do4Var.i() * do4Var.D);
        layoutParams.width = i;
        do4Var.B = i;
        sj8 sj8Var = do4Var.b;
        int X = sj8Var.X();
        int m0 = sj8Var.m0();
        float f = (X <= 0 || m0 <= 0) ? 0.5625f : m0 / X;
        int j = (int) (((int) (do4.j(f) * f)) * do4Var.D);
        layoutParams.height = j;
        do4Var.C = j;
        do4Var.v();
        do4Var.a.b.d();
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
                k43 k43Var = ((w33) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = k43Var.a;
                ImageView imageView = k43Var.b;
                if (k43Var.J) {
                    return true;
                }
                float f = k43Var.P.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                k43Var.P.f(scaleFactor, k43Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), k43Var.P.a() * (of4.z((imageView.getHeight() - k43Var.H) - (!k43Var.r ? pm.m : 0), k43Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                k43Var.r(false);
                return true;
            default:
                do4 do4Var = (do4) obj;
                do4Var.D = o3i.a(scaleGestureDetector.getScaleFactor() * do4Var.D, 0.75f, do4Var.E);
                do4Var.B = (int) (do4Var.i() * do4Var.D);
                sj8 sj8Var = do4Var.b;
                int X = sj8Var.X();
                int m0 = sj8Var.m0();
                float f2 = (X <= 0 || m0 <= 0) ? 0.5625f : m0 / X;
                do4Var.C = (int) (((int) (do4.j(f2) * f2)) * do4Var.D);
                pm.h3(new lj4(this, (byte) 6));
                float n = scaleGestureDetector.getFocusX() >= ((float) pm.q.x) / 2.0f ? (r0 - do4Var.B) - do4.n() : do4.n();
                ata ataVar = do4Var.H;
                if (ataVar.f) {
                    ataVar.m.i = n;
                } else {
                    ataVar.b = do4Var.F;
                    ataVar.c = true;
                    ataVar.m.i = n;
                }
                ataVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = do4Var.C;
                float e = do4.e(focusY2 - (f3 / 2.0f), f3);
                ata ataVar2 = do4Var.I;
                if (ataVar2.f) {
                    ataVar2.m.i = e;
                } else {
                    ataVar2.b = do4Var.G;
                    ataVar2.c = true;
                    ataVar2.m.i = e;
                }
                ataVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                do4 do4Var = (do4) this.b;
                WindowManager.LayoutParams layoutParams = do4Var.g;
                sj8 sj8Var = do4Var.b;
                if (do4Var.v) {
                    do4Var.v = false;
                    do4Var.S = false;
                    sj8Var.U();
                    pm.r(do4Var.U);
                }
                do4Var.w = true;
                layoutParams.width = (int) (do4Var.i() * do4Var.E);
                int X = sj8Var.X();
                int m0 = sj8Var.m0();
                float f = (X <= 0 || m0 <= 0) ? 0.5625f : m0 / X;
                layoutParams.height = (int) (((int) (do4.j(f) * f)) * do4Var.E);
                do4Var.v();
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
                do4 do4Var = (do4) this.b;
                ao4 c = ao4.c(do4Var.d);
                c.a.edit().putFloat("scale_factor", do4Var.D).apply();
                if (!do4Var.H.f && !do4Var.I.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    yn4 yn4Var = new yn4(this, arrayList);
                    ata ataVar = do4Var.H;
                    if (ataVar.f) {
                        ataVar.a(yn4Var);
                    } else {
                        arrayList.add(ataVar);
                    }
                    ata ataVar2 = do4Var.I;
                    if (!ataVar2.f) {
                        arrayList.add(ataVar2);
                        break;
                    } else {
                        ataVar2.a(yn4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
