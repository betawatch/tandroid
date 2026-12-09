// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj3 implements lo5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tj3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // lo5
    public final void a(enb enbVar, RectF rectF) {
        byte b = this.a;
        enbVar.b = true;
    }

    @Override // lo5
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var = (bm3) eVar;
                ul3 ul3Var = (ul3) frameLayout;
                PointF pointF = (PointF) obj;
                il3 il3Var = bm3Var.D0;
                int i = 0;
                int alpha = il3Var != null ? (int) (il3Var.getAlpha() * 255.0f) : 0;
                am3[] am3VarArr = bm3Var.f0;
                int length = am3VarArr.length;
                while (i < length) {
                    am3 am3Var = am3VarArr[i];
                    if (am3Var != null && am3Var.getVisibility() == 0 && am3Var.getAlpha() > 0.0f) {
                        float s3 = bm3Var.s3();
                        if (am3Var.G != null && s3 > 0.0f) {
                            if (!prc.b(am3Var.a, ul3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                am3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            xl3 xl3Var = am3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            dm0.b(xl3Var, canvas2, rectF2, xl3Var, ul3Var, 255 - alpha);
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
                il3 il3Var2 = bm3Var.D0;
                if (il3Var2 != null && il3Var2.getVisibility() == 0 && bm3Var.D0.getAlpha() > 0.0f) {
                    il3 il3Var3 = bm3Var.D0;
                    dm0.b(il3Var3, canvas3, rectF3, il3Var3, ul3Var, alpha);
                    break;
                }
                break;
            default:
                hab habVar = (hab) eVar;
                fe feVar = (fe) obj;
                h9b h9bVar = habVar.T;
                if (h9bVar != null) {
                    dm0.a(h9bVar, canvas, rectF, h9bVar, frameLayout);
                }
                ei1 ei1Var = habVar.j0;
                if (ei1Var != null) {
                    hf9 hf9Var = ei1Var.G;
                    dm0.a(hf9Var, canvas, rectF, hf9Var, frameLayout);
                }
                vk1 vk1Var = habVar.k0;
                if (vk1Var != null && vk1Var.getParent() == habVar.i0 && habVar.k0.getVisibility() == 0) {
                    habVar.k0.d(canvas, rectF, feVar);
                    break;
                }
                break;
        }
    }
}
