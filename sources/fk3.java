// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk3 implements fp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fk3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // fp5
    public final void a(lob lobVar, RectF rectF) {
        byte b = this.a;
        lobVar.b = true;
    }

    @Override // fp5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                nm3 nm3Var = (nm3) eVar;
                gm3 gm3Var = (gm3) frameLayout;
                PointF pointF = (PointF) obj;
                ul3 ul3Var = nm3Var.D0;
                int i = 0;
                int alpha = ul3Var != null ? (int) (ul3Var.getAlpha() * 255.0f) : 0;
                mm3[] mm3VarArr = nm3Var.f0;
                int length = mm3VarArr.length;
                while (i < length) {
                    mm3 mm3Var = mm3VarArr[i];
                    if (mm3Var != null && mm3Var.getVisibility() == 0 && mm3Var.getAlpha() > 0.0f) {
                        float t3 = nm3Var.t3();
                        if (mm3Var.G != null && t3 > 0.0f) {
                            if (!ysc.b(mm3Var.a, gm3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                mm3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            jm3 jm3Var = mm3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            em0.b(jm3Var, canvas2, rectF2, jm3Var, gm3Var, 255 - alpha);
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
                ul3 ul3Var2 = nm3Var.D0;
                if (ul3Var2 != null && ul3Var2.getVisibility() == 0 && nm3Var.D0.getAlpha() > 0.0f) {
                    ul3 ul3Var3 = nm3Var.D0;
                    em0.b(ul3Var3, canvas3, rectF3, ul3Var3, gm3Var, alpha);
                    break;
                }
                break;
            default:
                pbb pbbVar = (pbb) eVar;
                fe feVar = (fe) obj;
                pab pabVar = pbbVar.T;
                if (pabVar != null) {
                    em0.a(pabVar, canvas, rectF, pabVar, frameLayout);
                }
                fi1 fi1Var = pbbVar.j0;
                if (fi1Var != null) {
                    ag9 ag9Var = fi1Var.G;
                    em0.a(ag9Var, canvas, rectF, ag9Var, frameLayout);
                }
                vk1 vk1Var = pbbVar.k0;
                if (vk1Var != null && vk1Var.getParent() == pbbVar.i0 && pbbVar.k0.getVisibility() == 0) {
                    pbbVar.k0.d(canvas, rectF, feVar);
                    break;
                }
                break;
        }
    }
}
