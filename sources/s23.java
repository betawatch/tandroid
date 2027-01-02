// default package

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s23 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s23(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        jm4 jm4Var = (jm4) this.b;
        WindowManager.LayoutParams layoutParams = jm4Var.g;
        int i = (int) (jm4Var.i() * jm4Var.D);
        layoutParams.width = i;
        jm4Var.B = i;
        yg8 yg8Var = jm4Var.b;
        int Q = yg8Var.Q();
        int f0 = yg8Var.f0();
        float f = (Q <= 0 || f0 <= 0) ? 0.5625f : f0 / Q;
        int j = (int) (((int) (jm4.j(f) * f)) * jm4Var.D);
        layoutParams.height = j;
        jm4Var.C = j;
        jm4Var.v();
        jm4Var.a.b.c();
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
                h33 h33Var = ((t23) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = h33Var.a;
                ImageView imageView = h33Var.b;
                if (h33Var.J) {
                    return true;
                }
                float f = h33Var.P.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                h33Var.P.f(scaleFactor, h33Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), h33Var.P.a() * (vd4.z((imageView.getHeight() - h33Var.H) - (!h33Var.r ? pm.m : 0), h33Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                h33Var.r(false);
                return true;
            default:
                jm4 jm4Var = (jm4) obj;
                jm4Var.D = s3i.a(scaleGestureDetector.getScaleFactor() * jm4Var.D, 0.75f, jm4Var.E);
                jm4Var.B = (int) (jm4Var.i() * jm4Var.D);
                yg8 yg8Var = jm4Var.b;
                int Q = yg8Var.Q();
                int f0 = yg8Var.f0();
                float f2 = (Q <= 0 || f0 <= 0) ? 0.5625f : f0 / Q;
                jm4Var.C = (int) (((int) (jm4.j(f2) * f2)) * jm4Var.D);
                pm.h3(new sh4(this, (byte) 6));
                float n = scaleGestureDetector.getFocusX() >= ((float) pm.q.x) / 2.0f ? (r0 - jm4Var.B) - jm4.n() : jm4.n();
                eoa eoaVar = jm4Var.H;
                if (eoaVar.f) {
                    eoaVar.m.i = n;
                } else {
                    eoaVar.b = jm4Var.F;
                    eoaVar.c = true;
                    eoaVar.m.i = n;
                }
                eoaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = jm4Var.C;
                float e = jm4.e(focusY2 - (f3 / 2.0f), f3);
                eoa eoaVar2 = jm4Var.I;
                if (eoaVar2.f) {
                    eoaVar2.m.i = e;
                } else {
                    eoaVar2.b = jm4Var.G;
                    eoaVar2.c = true;
                    eoaVar2.m.i = e;
                }
                eoaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                jm4 jm4Var = (jm4) this.b;
                WindowManager.LayoutParams layoutParams = jm4Var.g;
                yg8 yg8Var = jm4Var.b;
                if (jm4Var.v) {
                    jm4Var.v = false;
                    jm4Var.S = false;
                    yg8Var.O();
                    pm.r(jm4Var.U);
                }
                jm4Var.w = true;
                layoutParams.width = (int) (jm4Var.i() * jm4Var.E);
                int Q = yg8Var.Q();
                int f0 = yg8Var.f0();
                float f = (Q <= 0 || f0 <= 0) ? 0.5625f : f0 / Q;
                layoutParams.height = (int) (((int) (jm4.j(f) * f)) * jm4Var.E);
                jm4Var.v();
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
                jm4 jm4Var = (jm4) this.b;
                gm4 c = gm4.c(jm4Var.d);
                c.a.edit().putFloat("scale_factor", jm4Var.D).apply();
                if (!jm4Var.H.f && !jm4Var.I.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    em4 em4Var = new em4(this, arrayList);
                    eoa eoaVar = jm4Var.H;
                    if (eoaVar.f) {
                        eoaVar.a(em4Var);
                    } else {
                        arrayList.add(eoaVar);
                    }
                    eoa eoaVar2 = jm4Var.I;
                    if (!eoaVar2.f) {
                        arrayList.add(eoaVar2);
                        break;
                    } else {
                        eoaVar2.a(em4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
