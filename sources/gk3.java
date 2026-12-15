// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk3 implements kp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gk3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // kp5
    public final void a(xob xobVar, RectF rectF) {
        byte b = this.a;
        xobVar.b = true;
    }

    @Override // kp5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                om3 om3Var = (om3) eVar;
                hm3 hm3Var = (hm3) frameLayout;
                PointF pointF = (PointF) obj;
                vl3 vl3Var = om3Var.D0;
                int i = 0;
                int alpha = vl3Var != null ? (int) (vl3Var.getAlpha() * 255.0f) : 0;
                nm3[] nm3VarArr = om3Var.f0;
                int length = nm3VarArr.length;
                while (i < length) {
                    nm3 nm3Var = nm3VarArr[i];
                    if (nm3Var != null && nm3Var.getVisibility() == 0 && nm3Var.getAlpha() > 0.0f) {
                        float t3 = om3Var.t3();
                        if (nm3Var.G != null && t3 > 0.0f) {
                            if (!ktc.b(nm3Var.a, hm3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                nm3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            km3 km3Var = nm3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            em0.b(km3Var, canvas2, rectF2, km3Var, hm3Var, 255 - alpha);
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
                vl3 vl3Var2 = om3Var.D0;
                if (vl3Var2 != null && vl3Var2.getVisibility() == 0 && om3Var.D0.getAlpha() > 0.0f) {
                    vl3 vl3Var3 = om3Var.D0;
                    em0.b(vl3Var3, canvas3, rectF3, vl3Var3, hm3Var, alpha);
                    break;
                }
                break;
            default:
                vbb vbbVar = (vbb) eVar;
                fe feVar = (fe) obj;
                vab vabVar = vbbVar.T;
                if (vabVar != null) {
                    em0.a(vabVar, canvas, rectF, vabVar, frameLayout);
                }
                fi1 fi1Var = vbbVar.j0;
                if (fi1Var != null) {
                    gg9 gg9Var = fi1Var.G;
                    em0.a(gg9Var, canvas, rectF, gg9Var, frameLayout);
                }
                vk1 vk1Var = vbbVar.k0;
                if (vk1Var != null && vk1Var.getParent() == vbbVar.i0 && vbbVar.k0.getVisibility() == 0) {
                    vbbVar.k0.d(canvas, rectF, feVar);
                    break;
                }
                break;
        }
    }
}
