// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk3 implements np5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uk3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // np5
    public final void a(epb epbVar, RectF rectF) {
        byte b = this.a;
        epbVar.b = true;
    }

    @Override // np5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                an3 an3Var = (an3) eVar;
                tm3 tm3Var = (tm3) frameLayout;
                PointF pointF = (PointF) obj;
                im3 im3Var = an3Var.G0;
                int i = 0;
                int alpha = im3Var != null ? (int) (im3Var.getAlpha() * 255.0f) : 0;
                zm3[] zm3VarArr = an3Var.i0;
                int length = zm3VarArr.length;
                while (i < length) {
                    zm3 zm3Var = zm3VarArr[i];
                    if (zm3Var != null && zm3Var.getVisibility() == 0 && zm3Var.getAlpha() > 0.0f) {
                        float A3 = an3Var.A3();
                        if (zm3Var.J != null && A3 > 0.0f) {
                            if (!tjf.b(zm3Var.a, tm3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                zm3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            wm3 wm3Var = zm3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            vm0.b(wm3Var, canvas2, rectF2, wm3Var, tm3Var, 255 - alpha);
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
                im3 im3Var2 = an3Var.G0;
                if (im3Var2 != null && im3Var2.getVisibility() == 0 && an3Var.G0.getAlpha() > 0.0f) {
                    im3 im3Var3 = an3Var.G0;
                    vm0.b(im3Var3, canvas3, rectF3, im3Var3, tm3Var, alpha);
                    break;
                }
                break;
            default:
                sbb sbbVar = (sbb) eVar;
                bf bfVar = (bf) obj;
                rz5 rz5Var = sbbVar.W;
                if (rz5Var != null) {
                    vm0.a(rz5Var, canvas, rectF, rz5Var, frameLayout);
                }
                hi1 hi1Var = sbbVar.m0;
                if (hi1Var != null) {
                    ch9 ch9Var = hi1Var.J;
                    vm0.a(ch9Var, canvas, rectF, ch9Var, frameLayout);
                }
                zk1 zk1Var = sbbVar.n0;
                if (zk1Var != null && zk1Var.getParent() == sbbVar.l0 && sbbVar.n0.getVisibility() == 0) {
                    sbbVar.n0.d(canvas, rectF, bfVar);
                    break;
                }
                break;
        }
    }
}
