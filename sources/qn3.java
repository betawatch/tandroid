// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn3 implements yu5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qn3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // yu5
    public final void a(mxb mxbVar, RectF rectF) {
        byte b = this.a;
        mxbVar.b = true;
    }

    @Override // yu5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                yp3 yp3Var = (yp3) eVar;
                rp3 rp3Var = (rp3) frameLayout;
                PointF pointF = (PointF) obj;
                fp3 fp3Var = yp3Var.G0;
                int i = 0;
                int alpha = fp3Var != null ? (int) (fp3Var.getAlpha() * 255.0f) : 0;
                xp3[] xp3VarArr = yp3Var.i0;
                int length = xp3VarArr.length;
                while (i < length) {
                    xp3 xp3Var = xp3VarArr[i];
                    if (xp3Var != null && xp3Var.getVisibility() == 0 && xp3Var.getAlpha() > 0.0f) {
                        float A3 = yp3Var.A3();
                        if (xp3Var.J != null && A3 > 0.0f) {
                            if (!tne.b(xp3Var.a, rp3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                xp3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            up3 up3Var = xp3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            rn0.b(up3Var, canvas2, rectF2, up3Var, rp3Var, 255 - alpha);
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
                fp3 fp3Var2 = yp3Var.G0;
                if (fp3Var2 != null && fp3Var2.getVisibility() == 0 && yp3Var.G0.getAlpha() > 0.0f) {
                    fp3 fp3Var3 = yp3Var.G0;
                    rn0.b(fp3Var3, canvas3, rectF3, fp3Var3, rp3Var, alpha);
                    break;
                }
                break;
            default:
                fkb fkbVar = (fkb) eVar;
                ff ffVar = (ff) obj;
                gjb gjbVar = fkbVar.W;
                if (gjbVar != null) {
                    rn0.a(gjbVar, canvas, rectF, gjbVar, frameLayout);
                }
                qj1 qj1Var = fkbVar.m0;
                if (qj1Var != null) {
                    pn9 pn9Var = qj1Var.J;
                    rn0.a(pn9Var, canvas, rectF, pn9Var, frameLayout);
                }
                im1 im1Var = fkbVar.n0;
                if (im1Var != null && im1Var.getParent() == fkbVar.l0 && fkbVar.n0.getVisibility() == 0) {
                    fkbVar.n0.d(canvas, rectF, ffVar);
                    break;
                }
                break;
        }
    }
}
