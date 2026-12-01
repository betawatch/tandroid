// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi3 implements yl5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pi3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // yl5
    public final void a(ujb ujbVar, RectF rectF) {
        byte b = this.a;
        ujbVar.b = true;
    }

    @Override // yl5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = (yk3) eVar;
                rk3 rk3Var = (rk3) frameLayout;
                PointF pointF = (PointF) obj;
                fk3 fk3Var = yk3Var.D0;
                int i = 0;
                int alpha = fk3Var != null ? (int) (fk3Var.getAlpha() * 255.0f) : 0;
                xk3[] xk3VarArr = yk3Var.f0;
                int length = xk3VarArr.length;
                while (i < length) {
                    xk3 xk3Var = xk3VarArr[i];
                    if (xk3Var != null && xk3Var.getVisibility() == 0 && xk3Var.getAlpha() > 0.0f) {
                        float t3 = yk3Var.t3();
                        if (xk3Var.G != null && t3 > 0.0f) {
                            if (!eoc.b(xk3Var.a, rk3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                xk3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            uk3 uk3Var = xk3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            fl0.b(uk3Var, canvas2, rectF2, uk3Var, rk3Var, 255 - alpha);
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
                fk3 fk3Var2 = yk3Var.D0;
                if (fk3Var2 != null && fk3Var2.getVisibility() == 0 && yk3Var.D0.getAlpha() > 0.0f) {
                    fk3 fk3Var3 = yk3Var.D0;
                    fl0.b(fk3Var3, canvas3, rectF3, fk3Var3, rk3Var, alpha);
                    break;
                }
                break;
            default:
                w6b w6bVar = (w6b) eVar;
                jd jdVar = (jd) obj;
                v5b v5bVar = w6bVar.T;
                if (v5bVar != null) {
                    fl0.a(v5bVar, canvas, rectF, v5bVar, frameLayout);
                }
                hh1 hh1Var = w6bVar.j0;
                if (hh1Var != null) {
                    ub9 ub9Var = hh1Var.G;
                    fl0.a(ub9Var, canvas, rectF, ub9Var, frameLayout);
                }
                wj1 wj1Var = w6bVar.k0;
                if (wj1Var != null && wj1Var.getParent() == w6bVar.i0 && w6bVar.k0.getVisibility() == 0) {
                    w6bVar.k0.d(canvas, rectF, jdVar);
                    break;
                }
                break;
        }
    }
}
