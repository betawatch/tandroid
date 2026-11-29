// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si3 implements sk5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ si3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // sk5
    public final void a(rhb rhbVar, RectF rectF) {
        byte b = this.a;
        rhbVar.b = true;
    }

    @Override // sk5
    public final void g(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                bl3 bl3Var = (bl3) eVar;
                uk3 uk3Var = (uk3) frameLayout;
                PointF pointF = (PointF) obj;
                hk3 hk3Var = bl3Var.D0;
                int i = 0;
                int alpha = hk3Var != null ? (int) (hk3Var.getAlpha() * 255.0f) : 0;
                al3[] al3VarArr = bl3Var.f0;
                int length = al3VarArr.length;
                while (i < length) {
                    al3 al3Var = al3VarArr[i];
                    if (al3Var != null && al3Var.getVisibility() == 0 && al3Var.getAlpha() > 0.0f) {
                        float t3 = bl3Var.t3();
                        if (al3Var.G != null && t3 > 0.0f) {
                            if (!amc.b(al3Var.a, uk3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                al3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            xk3 xk3Var = al3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            ul0.b(xk3Var, canvas2, rectF2, xk3Var, uk3Var, 255 - alpha);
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
                hk3 hk3Var2 = bl3Var.D0;
                if (hk3Var2 != null && hk3Var2.getVisibility() == 0 && bl3Var.D0.getAlpha() > 0.0f) {
                    hk3 hk3Var3 = bl3Var.D0;
                    ul0.b(hk3Var3, canvas3, rectF3, hk3Var3, uk3Var, alpha);
                    break;
                }
                break;
            default:
                q4b q4bVar = (q4b) eVar;
                ke keVar = (ke) obj;
                q3b q3bVar = q4bVar.T;
                if (q3bVar != null) {
                    ul0.a(q3bVar, canvas, rectF, q3bVar, frameLayout);
                }
                th1 th1Var = q4bVar.j0;
                if (th1Var != null) {
                    u99 u99Var = th1Var.G;
                    ul0.a(u99Var, canvas, rectF, u99Var, frameLayout);
                }
                jk1 jk1Var = q4bVar.k0;
                if (jk1Var != null && jk1Var.getParent() == q4bVar.i0 && q4bVar.k0.getVisibility() == 0) {
                    q4bVar.k0.d(canvas, rectF, keVar);
                    break;
                }
                break;
        }
    }
}
