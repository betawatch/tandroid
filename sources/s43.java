// default package

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class s43 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        wn4 wn4Var = (wn4) this.b;
        WindowManager.LayoutParams layoutParams = wn4Var.f;
        int i = (int) (wn4Var.i() * wn4Var.C);
        layoutParams.width = i;
        wn4Var.A = i;
        yi8 yi8Var = wn4Var.b;
        int R = yi8Var.R();
        int n0 = yi8Var.n0();
        float f = (R <= 0 || n0 <= 0) ? 0.5625f : n0 / R;
        int j = (int) (((int) (wn4.j(f) * f)) * wn4Var.C);
        layoutParams.height = j;
        wn4Var.B = j;
        wn4Var.v();
        wn4Var.a.b.d();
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
                h53 h53Var = ((t43) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = h53Var.a;
                ImageView imageView = h53Var.b;
                if (h53Var.G) {
                    return true;
                }
                float f = h53Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                h53Var.M.f(scaleFactor, h53Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), h53Var.M.a() * (nf4.y((imageView.getHeight() - h53Var.E) - (!h53Var.r ? gl.m : 0), h53Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                h53Var.r(false);
                return true;
            default:
                wn4 wn4Var = (wn4) obj;
                wn4Var.C = bze.a(scaleGestureDetector.getScaleFactor() * wn4Var.C, 0.75f, wn4Var.D);
                wn4Var.A = (int) (wn4Var.i() * wn4Var.C);
                yi8 yi8Var = wn4Var.b;
                int R = yi8Var.R();
                int n0 = yi8Var.n0();
                float f2 = (R <= 0 || n0 <= 0) ? 0.5625f : n0 / R;
                wn4Var.B = (int) (((int) (wn4.j(f2) * f2)) * wn4Var.C);
                gl.d3(new lj4(this, (byte) 4));
                float n = scaleGestureDetector.getFocusX() >= ((float) gl.q.x) / 2.0f ? (r0 - wn4Var.A) - wn4.n() : wn4.n();
                uua uuaVar = wn4Var.G;
                if (uuaVar.f) {
                    uuaVar.m.i = n;
                } else {
                    uuaVar.b = wn4Var.E;
                    uuaVar.c = true;
                    uuaVar.m.i = n;
                }
                uuaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = wn4Var.B;
                float e = wn4.e(focusY2 - (f3 / 2.0f), f3);
                uua uuaVar2 = wn4Var.H;
                if (uuaVar2.f) {
                    uuaVar2.m.i = e;
                } else {
                    uuaVar2.b = wn4Var.F;
                    uuaVar2.c = true;
                    uuaVar2.m.i = e;
                }
                uuaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                wn4 wn4Var = (wn4) this.b;
                WindowManager.LayoutParams layoutParams = wn4Var.f;
                yi8 yi8Var = wn4Var.b;
                if (wn4Var.u) {
                    wn4Var.u = false;
                    wn4Var.R = false;
                    yi8Var.Q();
                    gl.r(wn4Var.T);
                }
                wn4Var.v = true;
                layoutParams.width = (int) (wn4Var.i() * wn4Var.D);
                int R = yi8Var.R();
                int n0 = yi8Var.n0();
                float f = (R <= 0 || n0 <= 0) ? 0.5625f : n0 / R;
                layoutParams.height = (int) (((int) (wn4.j(f) * f)) * wn4Var.D);
                wn4Var.v();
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
                wn4 wn4Var = (wn4) this.b;
                sn4 b = sn4.b(wn4Var.d);
                b.a.edit().putFloat("scale_factor", wn4Var.C).apply();
                if (!wn4Var.G.f && !wn4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    qn4 qn4Var = new qn4(this, arrayList);
                    uua uuaVar = wn4Var.G;
                    if (uuaVar.f) {
                        uuaVar.a(qn4Var);
                    } else {
                        arrayList.add(uuaVar);
                    }
                    uua uuaVar2 = wn4Var.H;
                    if (!uuaVar2.f) {
                        arrayList.add(uuaVar2);
                        break;
                    } else {
                        uuaVar2.a(qn4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
