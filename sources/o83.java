// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o83 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        su4 su4Var = (su4) this.b;
        WindowManager.LayoutParams layoutParams = su4Var.g;
        int i = (int) (su4Var.i() * su4Var.D);
        layoutParams.width = i;
        su4Var.B = i;
        iv8 iv8Var = su4Var.b;
        int Y = iv8Var.Y();
        int p0 = iv8Var.p0();
        float f = (Y <= 0 || p0 <= 0) ? 0.5625f : p0 / Y;
        int j = (int) (((int) (su4.j(f) * f)) * su4Var.D);
        layoutParams.height = j;
        su4Var.C = j;
        su4Var.v();
        su4Var.a.b.d();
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
                d93 d93Var = ((p83) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = d93Var.a;
                ImageView imageView = d93Var.b;
                if (d93Var.J) {
                    return true;
                }
                float f = d93Var.P.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                d93Var.P.f(scaleFactor, d93Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), d93Var.P.a() * (rl4.y((imageView.getHeight() - d93Var.H) - (!d93Var.r ? cn.m : 0), d93Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                d93Var.r(false);
                return true;
            default:
                su4 su4Var = (su4) obj;
                su4Var.D = qhf.a(scaleGestureDetector.getScaleFactor() * su4Var.D, 0.75f, su4Var.E);
                su4Var.B = (int) (su4Var.i() * su4Var.D);
                iv8 iv8Var = su4Var.b;
                int Y = iv8Var.Y();
                int p0 = iv8Var.p0();
                float f2 = (Y <= 0 || p0 <= 0) ? 0.5625f : p0 / Y;
                su4Var.C = (int) (((int) (su4.j(f2) * f2)) * su4Var.D);
                cn.g3(new dp4(this, (byte) 8));
                float n = scaleGestureDetector.getFocusX() >= ((float) cn.q.x) / 2.0f ? (r0 - su4Var.B) - su4.n() : su4.n();
                g9b g9bVar = su4Var.H;
                if (g9bVar.f) {
                    g9bVar.m.i = n;
                } else {
                    g9bVar.b = su4Var.F;
                    g9bVar.c = true;
                    g9bVar.m.i = n;
                }
                g9bVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = su4Var.C;
                float e = su4.e(focusY2 - (f3 / 2.0f), f3);
                g9b g9bVar2 = su4Var.I;
                if (g9bVar2.f) {
                    g9bVar2.m.i = e;
                } else {
                    g9bVar2.b = su4Var.G;
                    g9bVar2.c = true;
                    g9bVar2.m.i = e;
                }
                g9bVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                su4 su4Var = (su4) this.b;
                WindowManager.LayoutParams layoutParams = su4Var.g;
                iv8 iv8Var = su4Var.b;
                if (su4Var.v) {
                    su4Var.v = false;
                    su4Var.S = false;
                    iv8Var.W();
                    cn.r(su4Var.U);
                }
                su4Var.w = true;
                layoutParams.width = (int) (su4Var.i() * su4Var.E);
                int Y = iv8Var.Y();
                int p0 = iv8Var.p0();
                float f = (Y <= 0 || p0 <= 0) ? 0.5625f : p0 / Y;
                layoutParams.height = (int) (((int) (su4.j(f) * f)) * su4Var.E);
                su4Var.v();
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
                su4 su4Var = (su4) this.b;
                up4 A = up4.A(su4Var.d);
                ((SharedPreferences) A.b).edit().putFloat("scale_factor", su4Var.D).apply();
                if (!su4Var.H.f && !su4Var.I.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    ou4 ou4Var = new ou4(this, arrayList);
                    g9b g9bVar = su4Var.H;
                    if (g9bVar.f) {
                        g9bVar.a(ou4Var);
                    } else {
                        arrayList.add(g9bVar);
                    }
                    g9b g9bVar2 = su4Var.I;
                    if (!g9bVar2.f) {
                        arrayList.add(g9bVar2);
                        break;
                    } else {
                        g9bVar2.a(ou4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
