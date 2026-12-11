// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj3 implements ko5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sj3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // ko5
    public final void a(anb anbVar, RectF rectF) {
        byte b = this.a;
        anbVar.b = true;
    }

    @Override // ko5
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                am3 am3Var = (am3) eVar;
                tl3 tl3Var = (tl3) frameLayout;
                PointF pointF = (PointF) obj;
                hl3 hl3Var = am3Var.D0;
                int i = 0;
                int alpha = hl3Var != null ? (int) (hl3Var.getAlpha() * 255.0f) : 0;
                zl3[] zl3VarArr = am3Var.f0;
                int length = zl3VarArr.length;
                while (i < length) {
                    zl3 zl3Var = zl3VarArr[i];
                    if (zl3Var != null && zl3Var.getVisibility() == 0 && zl3Var.getAlpha() > 0.0f) {
                        float t3 = am3Var.t3();
                        if (zl3Var.G != null && t3 > 0.0f) {
                            if (!frc.b(zl3Var.a, tl3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                zl3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            wl3 wl3Var = zl3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            em0.b(wl3Var, canvas2, rectF2, wl3Var, tl3Var, 255 - alpha);
                            i++;
                            canvas = canvas2;
                            rectF = rectF2;
                        }
                    }
                    canvas2 = canvas;
                    rectF2 = rectF;
                    i++;
                    canvas = canvas2;
                    rectF = rectF2;
                }
                Canvas canvas3 = canvas;
                RectF rectF3 = rectF;
                hl3 hl3Var2 = am3Var.D0;
                if (hl3Var2 != null && hl3Var2.getVisibility() == 0 && am3Var.D0.getAlpha() > 0.0f) {
                    hl3 hl3Var3 = am3Var.D0;
                    em0.b(hl3Var3, canvas3, rectF3, hl3Var3, tl3Var, alpha);
                    break;
                }
                break;
            default:
                cab cabVar = (cab) eVar;
                ee eeVar = (ee) obj;
                c9b c9bVar = cabVar.T;
                if (c9bVar != null) {
                    em0.a(c9bVar, canvas, rectF, c9bVar, frameLayout);
                }
                ci1 ci1Var = cabVar.j0;
                if (ci1Var != null) {
                    ye9 ye9Var = ci1Var.G;
                    em0.a(ye9Var, canvas, rectF, ye9Var, frameLayout);
                }
                sk1 sk1Var = cabVar.k0;
                if (sk1Var != null && sk1Var.getParent() == cabVar.i0 && cabVar.k0.getVisibility() == 0) {
                    cabVar.k0.d(canvas, rectF, eeVar);
                    break;
                }
                break;
        }
    }
}
